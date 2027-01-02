package com.willchu.myartviewer.domains.shared.models

data class Artwork(
    val id: Int,
    val title: String,
    val author: String,
    val imageLink: String?,
    val previewDescription: String,
    val description: String,
    val date: String,
    val medium: String,
    val dimensions: String,
    val origin: String,
    val department: String,
    val credit: String,
    val isPublicDomain: Boolean
)