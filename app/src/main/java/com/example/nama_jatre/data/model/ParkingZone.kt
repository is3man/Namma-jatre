package com.example.nama_jatre.data.model

data class ParkingZone(
    var id: String = "",
    var name: String = "",
    var latitude: Double = 0.0,
    var longitude: Double = 0.0,
    var type: String = "Parking" // Parking, FirstAid, Stall, Stage
)
