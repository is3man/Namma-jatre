package com.example.nama_jatre.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.nama_jatre.data.model.Event
import com.example.nama_jatre.data.model.LostItem
import com.example.nama_jatre.data.model.ParkingZone
import com.example.nama_jatre.data.model.Story
import com.example.nama_jatre.data.repository.FirebaseRepository

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = FirebaseRepository(application.applicationContext)

    private val _events = MutableLiveData<List<Event>>()
    val events: LiveData<List<Event>> = _events

    private val _lostItems = MutableLiveData<List<LostItem>>()
    val lostItems: LiveData<List<LostItem>> = _lostItems

    private val _stories = MutableLiveData<List<Story>>()
    val stories: LiveData<List<Story>> = _stories

    private val _parkingZones = MutableLiveData<List<ParkingZone>>()
    val parkingZones: LiveData<List<ParkingZone>> = _parkingZones

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchEvents() {
        repository.getEvents({ list ->
            _events.postValue(list)
        }, { err ->
            _error.postValue(err)
        })
    }

    fun fetchLostItems() {
        repository.getLostItems({ list ->
            _lostItems.postValue(list)
        }, { err ->
            _error.postValue(err)
        })
    }

    fun reportLostItem(item: LostItem, imageUri: Uri?, onSuccess: () -> Unit, onError: (String) -> Unit) {
        repository.reportLostItem(item, imageUri, {
            fetchLostItems()
            onSuccess()
        }, { err ->
            _error.postValue(err)
            onError(err)
        })
    }

    fun fetchStories() {
        repository.getStories({ list ->
            _stories.postValue(list)
        }, { err ->
            _error.postValue(err)
        })
    }

    fun fetchParkingZones() {
        repository.getParkingZones({ list ->
            _parkingZones.postValue(list)
        }, { err ->
            _error.postValue(err)
        })
    }
}
