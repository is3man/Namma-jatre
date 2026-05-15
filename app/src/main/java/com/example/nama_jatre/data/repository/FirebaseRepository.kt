package com.example.nama_jatre.data.repository

import android.content.Context
import android.net.Uri
import com.example.nama_jatre.R
import com.example.nama_jatre.data.model.Event
import com.example.nama_jatre.data.model.LostItem
import com.example.nama_jatre.data.model.ParkingZone
import com.example.nama_jatre.data.model.Story
import com.example.nama_jatre.utils.Constants
import com.example.nama_jatre.utils.NetworkUtils
import com.google.firebase.FirebaseApp
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.storage.FirebaseStorage

class FirebaseRepository(private val context: Context) {
    private val database: FirebaseDatabase?
        get() = if (FirebaseApp.getApps(context).isNotEmpty()) FirebaseDatabase.getInstance() else null

    private fun canUseFirebase(onError: (String) -> Unit): Boolean {
        if (!NetworkUtils.isOnline(context)) {
            return false
        }
        if (database == null) {
            return false
        }
        return true
    }

    fun getEvents(onResult: (List<Event>) -> Unit, onError: (String) -> Unit) {
        val seeds = FestivalSeedDataProvider.liveEvents(context)
        onResult(seeds.sortedWith(compareBy<Event> { statusRank(it.status) }.thenBy { it.time }))

        if (!canUseFirebase(onError)) {
            return
        }
        database?.getReference(Constants.REF_EVENTS)
            ?.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val current = snapshot.children.mapNotNull { it.getValue(Event::class.java) }
                    val existingIds = current.map { it.id }.toSet()
                    val missing = seeds.filterNot { it.id in existingIds }
                    missing.forEach { event ->
                        database?.getReference(Constants.REF_EVENTS)?.child(event.id)?.setValue(event)
                    }
                    onResult((current + missing).sortedWith(compareBy<Event> { statusRank(it.status) }.thenBy { it.time }))
                }

                override fun onCancelled(error: DatabaseError) {
                    onError(error.message)
                }
            })
    }

    fun getLostItems(onResult: (List<LostItem>) -> Unit, onError: (String) -> Unit) {
        val seeds = FestivalSeedDataProvider.lostAndFoundItems(context)
        onResult(seeds.sortedByDescending { it.reportedTime })

        if (!canUseFirebase(onError)) {
            return
        }
        database?.getReference(Constants.REF_LOST_FOUND)
            ?.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val current = snapshot.children.mapNotNull { it.getValue(LostItem::class.java) }
                    val existingIds = current.map { it.id }.toSet()
                    val missing = seeds.filterNot { it.id in existingIds }
                    missing.forEach { item ->
                        database?.getReference(Constants.REF_LOST_FOUND)?.child(item.id)?.setValue(item)
                    }
                    onResult((current + missing).sortedByDescending { it.reportedTime })
                }

                override fun onCancelled(error: DatabaseError) {
                    onError(error.message)
                }
            })
    }

    fun reportLostItem(item: LostItem, imageUri: Uri?, onSuccess: () -> Unit, onError: (String) -> Unit) {
        if (!canUseFirebase(onError)) {
            DemoDataProvider.addLostItem(item)
            onSuccess()
            return
        }
        val ref = database?.getReference(Constants.REF_LOST_FOUND)?.push()
        if (ref == null) {
            onError(context.getString(R.string.error_firebase_not_configured))
            return
        }
        item.id = ref.key ?: ""
        if (imageUri != null) {
            val imageRef = FirebaseStorage.getInstance()
                .getReference("${Constants.REF_LOST_FOUND}/${item.id}.jpg")
            imageRef.putFile(imageUri)
                .addOnSuccessListener {
                    imageRef.downloadUrl
                        .addOnSuccessListener { uri ->
                            item.imageUrl = uri.toString()
                            saveLostItem(ref, item, onSuccess, onError)
                        }
                        .addOnFailureListener {
                            onError(it.message ?: context.getString(R.string.error_report_item_failed))
                        }
                }
                .addOnFailureListener {
                    onError(it.message ?: context.getString(R.string.error_report_item_failed))
                }
            return
        }
        saveLostItem(ref, item, onSuccess, onError)
    }

    private fun saveLostItem(
        ref: com.google.firebase.database.DatabaseReference,
        item: LostItem,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        ref.setValue(item)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener {
                onError(it.message ?: context.getString(R.string.error_report_item_failed))
            }
    }

    fun getStories(onResult: (List<Story>) -> Unit, onError: (String) -> Unit) {
        onResult(LocalStoriesProvider.getStories(context))
    }

    fun getParkingZones(onResult: (List<ParkingZone>) -> Unit, onError: (String) -> Unit) {
        if (!canUseFirebase(onError)) {
            onResult(DemoDataProvider.getParkingZones(context))
            return
        }
        database?.getReference(Constants.REF_PARKING)
            ?.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val zones = snapshot.children.mapNotNull { it.getValue(ParkingZone::class.java) }
                    onResult(zones.ifEmpty { DemoDataProvider.getParkingZones(context) })
                }

                override fun onCancelled(error: DatabaseError) {
                    onError(error.message)
                    onResult(DemoDataProvider.getParkingZones(context))
                }
            })
    }

    private fun statusRank(status: String): Int = when (status) {
        "Ongoing" -> 0
        "Upcoming" -> 1
        "Completed" -> 2
        else -> 3
    }
}
