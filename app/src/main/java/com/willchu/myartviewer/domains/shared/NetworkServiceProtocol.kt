package com.willchu.myartviewer.domains.shared

interface NetworkServiceProtocol {
    fun fetchArtWorkSummaries(page: Int)
}

class NetworkService: NetworkServiceProtocol {
    override fun fetchArtWorkSummaries(page: Int) {

    }
}