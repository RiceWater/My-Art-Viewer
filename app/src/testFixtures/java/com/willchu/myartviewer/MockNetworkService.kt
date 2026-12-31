package com.willchu.myartviewer

import com.willchu.myartviewer.domains.shared.NetworkServiceProtocol
import com.willchu.myartviewer.domains.shared.models.ArtworkDataResponse
import com.willchu.myartviewer.domains.shared.models.ArtworkResponse
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryListResponse
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryResponse
import java.io.IOException

class MockNetworkService(
    val pageLimit: Int? = null,
    val error: Pair<Int, IOException>? = null
) : NetworkServiceProtocol {
    override suspend fun fetchArtworkSummaries(
        page: Int,
        query: String
    ): ArtworkSummaryListResponse {
        error?.let {
            if (it.first == page) {
                throw it.second
            }
        }

        val currentItems = 12 * (page - 1)
        return if (pageLimit != null && page > pageLimit) {
            ArtworkSummaryListResponse(data = listOf())
        } else {
            val list = List(12) { index ->
                val id = index + 1 + currentItems
                ArtworkSummaryResponse(
                    id = id,
                    title = "String $id",
                    author = "String $id",
                    imageId = "String $id",
                    link = "String $id",
                )
            }
            if (query.isEmpty()) {
                ArtworkSummaryListResponse(data = list)
            } else {
                ArtworkSummaryListResponse(
                    data = list
                        .filter {
                            val isInTitle = it.title.contains(query)
                            if (it.author != null) {
                                isInTitle || it.author.contains(query)
                            } else {
                                isInTitle
                            }
                        }
                )
            }
        }
    }

    override suspend fun fetchArtwork(id: Int): ArtworkDataResponse {
        return ArtworkDataResponse(
            data = ArtworkResponse(
                id = id,
                title = "String",
                author = "Author",
                imageId = (id * 10).toString(),
                description = "Description",
                date = "Date",
                medium = "Medium used",
                dimensions = "Dimensions",
                origin = "Origin",
                department = "Department",
                credit = "Credit",
                isPublicDomain = id % 2 == 0
            )

        )
    }
}