package com.example.nama_jatre.data.model

data class LostItem(
    var id: String = "",
    var name: String = "",
    var description: String = "",
    var contactInfo: String = "",
    var imageUrl: String = "",
    var status: String = "Lost", // Lost, Found, Resolved
    var reportedTime: Long = System.currentTimeMillis()
)
