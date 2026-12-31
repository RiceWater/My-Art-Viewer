package com.willchu.myartviewer.domains.shared.models

data class ArtworkSummary(
    val id: Int,
    val title: String,
    val author: String,
    val imageLink: String?,
    val artworkLink: String,
    val isFavorite: Boolean
)

