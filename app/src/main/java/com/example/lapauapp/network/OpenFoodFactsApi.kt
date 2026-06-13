package com.example.lapauapp.network

import retrofit2.http.GET
import retrofit2.http.Path

// ── Retrofit interface — defines API endpoints ────────────────
interface OpenFoodFactsApi {

    // GET https://world.openfoodfacts.org/api/v2/product/{barcode}.json
    @GET("api/v2/product/{barcode}.json")
    suspend fun getProductByBarcode(
        @Path("barcode") barcode: String
    ): OpenFoodFactsResponse
}