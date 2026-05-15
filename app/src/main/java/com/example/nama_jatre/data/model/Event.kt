package com.example.nama_jatre.data.model

data class Event(
    var id: String = "",
    var name: String = "",
    var description: String = "",
    var time: String = "",
    var location: String = "",
    var status: String = "Upcoming" // Ongoing, Upcoming, Completed
)
