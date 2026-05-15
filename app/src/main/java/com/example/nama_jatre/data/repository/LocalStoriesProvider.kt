package com.example.nama_jatre.data.repository

import android.content.Context
import com.example.nama_jatre.R
import com.example.nama_jatre.data.model.Story

object LocalStoriesProvider {
    fun getStories(context: Context): List<Story> = listOf(
        Story(
            id = "origin",
            title = context.getString(R.string.story_origin_title),
            content = context.getString(R.string.story_origin_content),
            category = context.getString(R.string.story_category_heritage)
        ),
        Story(
            id = "rangoli",
            title = context.getString(R.string.story_rangoli_title),
            content = context.getString(R.string.story_rangoli_content),
            category = context.getString(R.string.story_category_art)
        ),
        Story(
            id = "procession",
            title = context.getString(R.string.story_procession_title),
            content = context.getString(R.string.story_procession_content),
            category = context.getString(R.string.story_category_rituals)
        )
    )
}
