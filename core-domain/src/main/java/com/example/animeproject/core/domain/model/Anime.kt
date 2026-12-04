package com.example.animeproject.core.domain.model

data class Anime(
    val id: String,
    val title: String,
    val synopsis: String,
    val rating: String,
    val episodes: Int,
    val status: String,
    val posterUrl: String
)