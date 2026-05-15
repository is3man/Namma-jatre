package com.example.nama_jatre.data.repository

import android.content.Context
import com.example.nama_jatre.R
import com.example.nama_jatre.data.model.Event
import com.example.nama_jatre.data.model.LostItem

object FestivalSeedDataProvider {
    fun liveEvents(context: Context): List<Event> = listOf(
        Event(
            id = "live-maha-pooje",
            name = context.getString(R.string.seed_event_maha_pooje_name),
            description = context.getString(R.string.seed_event_maha_pooje_description),
            time = "07:30 AM",
            location = context.getString(R.string.seed_location_temple_courtyard),
            status = "Ongoing"
        ),
        Event(
            id = "live-annadanam",
            name = context.getString(R.string.seed_event_annadanam_name),
            description = context.getString(R.string.seed_event_annadanam_description),
            time = "12:30 PM",
            location = context.getString(R.string.seed_location_dining_pandal),
            status = "Ongoing"
        ),
        Event(
            id = "live-dollu-kunitha",
            name = context.getString(R.string.seed_event_dollu_name),
            description = context.getString(R.string.seed_event_dollu_description),
            time = "04:00 PM",
            location = context.getString(R.string.seed_location_cultural_stage),
            status = "Upcoming"
        ),
        Event(
            id = "live-ratha-yatre",
            name = context.getString(R.string.seed_event_ratha_name),
            description = context.getString(R.string.seed_event_ratha_description),
            time = "06:30 PM",
            location = context.getString(R.string.seed_location_main_street),
            status = "Upcoming"
        ),
        Event(
            id = "live-lamp-lighting",
            name = context.getString(R.string.seed_event_lamp_name),
            description = context.getString(R.string.seed_event_lamp_description),
            time = "07:15 PM",
            location = context.getString(R.string.seed_location_lake_steps),
            status = "Upcoming"
        ),
        Event(
            id = "live-folk-night",
            name = context.getString(R.string.seed_event_folk_night_name),
            description = context.getString(R.string.seed_event_folk_night_description),
            time = "08:00 PM",
            location = context.getString(R.string.seed_location_cultural_stage),
            status = "Upcoming"
        )
    )

    fun lostAndFoundItems(context: Context): List<LostItem> = listOf(
        LostItem(
            id = "lost-found-brass-keychain",
            name = context.getString(R.string.seed_lost_keychain_name),
            description = context.getString(R.string.seed_lost_keychain_description),
            contactInfo = context.getString(R.string.seed_contact_help_desk),
            status = "Found",
            reportedTime = System.currentTimeMillis() - 25 * 60 * 1000
        ),
        LostItem(
            id = "lost-found-wallet",
            name = context.getString(R.string.seed_lost_wallet_name),
            description = context.getString(R.string.seed_lost_wallet_description),
            contactInfo = context.getString(R.string.seed_contact_security_booth),
            status = "Found",
            reportedTime = System.currentTimeMillis() - 48 * 60 * 1000
        ),
        LostItem(
            id = "lost-found-spectacles",
            name = context.getString(R.string.seed_lost_spectacles_name),
            description = context.getString(R.string.seed_lost_spectacles_description),
            contactInfo = "9988776655",
            status = "Lost",
            reportedTime = System.currentTimeMillis() - 70 * 60 * 1000
        ),
        LostItem(
            id = "lost-found-child-band",
            name = context.getString(R.string.seed_lost_child_band_name),
            description = context.getString(R.string.seed_lost_child_band_description),
            contactInfo = context.getString(R.string.seed_contact_volunteer_tent),
            status = "Found",
            reportedTime = System.currentTimeMillis() - 95 * 60 * 1000
        ),
        LostItem(
            id = "lost-found-toy-car",
            name = context.getString(R.string.seed_lost_toy_name),
            description = context.getString(R.string.seed_lost_toy_description),
            contactInfo = "9000012345",
            status = "Lost",
            reportedTime = System.currentTimeMillis() - 130 * 60 * 1000
        )
    )
}
