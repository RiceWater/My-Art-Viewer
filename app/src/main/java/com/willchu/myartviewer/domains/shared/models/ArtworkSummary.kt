package com.willchu.myartviewer.domains.shared.models

data class ArtworkSummary(
    val id: Int,
    val title: String,
    val author: String,
    val imageId: String,
    val link: String,
    val isFavorite: Boolean
)