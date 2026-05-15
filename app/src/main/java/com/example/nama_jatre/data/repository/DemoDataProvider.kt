package com.example.nama_jatre.data.repository

import android.content.Context
import com.example.nama_jatre.R
import com.example.nama_jatre.data.model.Event
import com.example.nama_jatre.data.model.LostItem
import com.example.nama_jatre.data.model.ParkingZone

object DemoDataProvider {
    private val demoLostItems = mutableListOf<LostItem>()

    fun getEvents(context: Context): List<Event> = listOf(
        Event(
            id = "demo-pooja",
            name = context.getString(R.string.demo_event_pooja_name),
            description = context.getString(R.string.demo_event_pooja_description),
            time = "08:00 AM",
            location = context.getString(R.string.demo_location_temple),
            status = "Completed"
        ),
        Event(
            id = "demo-fair-open",
            name = "Stall Market Opening",
            description = "The main bazaar and food stalls are now open for visitors.",
            time = "10:30 AM",
            location = "Main Jatre Ground",
            status = "Ongoing"
        ),
        Event(
            id = "demo-procession",
            name = context.getString(R.string.demo_event_procession_name),
            description = context.getString(R.string.demo_event_procession_description),
            time = "06:30 PM",
            location = context.getString(R.string.demo_location_main_street),
            status = "Upcoming"
        ),
        Event(
            id = "demo-folk",
            name = context.getString(R.string.demo_event_folk_name),
            description = context.getString(R.string.demo_event_folk_description),
            time = "08:00 PM",
            location = context.getString(R.string.demo_location_stage),
            status = "Upcoming"
        ),
        Event(
            id = "demo-morning-chant",
            name = "Morning Devotional Chants",
            description = "Early morning group chanting at the temple hall.",
            time = "05:00 AM",
            location = "Temple Hall",
            status = "Completed"
        )
    )

    fun getLostItems(context: Context): List<LostItem> {
        if (demoLostItems.isEmpty()) {
            demoLostItems += listOf(
                LostItem(
                    id = "demo-key",
                    name = context.getString(R.string.demo_lost_key_name),
                    description = context.getString(R.string.demo_lost_key_description),
                    contactInfo = "9876543210",
                    status = "Found"
                ),
                LostItem(
                    id = "demo-wallet",
                    name = "Brown Leather Wallet",
                    description = "Found near the giant wheel. Contains some cash and a photo.",
                    contactInfo = "Help Desk - Stall 42",
                    status = "Found"
                ),
                LostItem(
                    id = "demo-spectacles",
                    name = "Black Frame Spectacles",
                    description = "Lost near the food court during the afternoon.",
                    contactInfo = "9988776655",
                    status = "Lost"
                ),
                LostItem(
                    id = "demo-toy",
                    name = "Blue Toy Car",
                    description = "A small child's toy lost near the main entrance.",
                    contactInfo = "9000012345",
                    status = "Lost"
                )
            )
        }
        return demoLostItems.toList()
    }

    fun addLostItem(item: LostItem) {
        item.id = "demo-${System.currentTimeMillis()}"
        demoLostItems.add(0, item)
    }

    fun getParkingZones(context: Context): List<ParkingZone> = listOf(
        ParkingZone("parking-east", context.getString(R.string.marker_parking_east), 15.3647, 75.1240, "Parking"),
        ParkingZone("parking-west", context.getString(R.string.marker_parking_west), 15.3662, 75.1188, "Parking"),
        ParkingZone("first-aid", context.getString(R.string.marker_first_aid), 15.3636, 75.1218, "FirstAid"),
        ParkingZone("emergency-gate", context.getString(R.string.marker_emergency_gate), 15.3628, 75.1261, "Emergency"),
        ParkingZone("stall-food", "Food Stalls Area", 15.3655, 75.1225, "Stall"),
        ParkingZone("stall-toys", "Toy & Craft Bazaar", 15.3642, 75.1210, "Stall"),
        ParkingZone("main-stage", "Main Cultural Stage", 15.3650, 75.1215, "Stage")
    )
}
