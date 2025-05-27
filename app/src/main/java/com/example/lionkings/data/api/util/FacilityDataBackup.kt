package com.example.lionkings.data.api.util

import com.example.lionkings.data.model.Facility
import com.example.lionkings.data.model.FacilityType
import com.example.lionkings.repository.FacilityRepository
import com.google.firebase.firestore.GeoPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FacilityDataBackup {
    /**
     * This function creates a list of facility items and stores it into the firestore database.
     * @author Rowen Zaal.
     */
    suspend fun seed(facilityRepository: FacilityRepository) = withContext(Dispatchers.IO) {
        val facilityList = listOf(
            Facility(
                name = "Toiletten Planetarium",
                location = GeoPoint(52.36734844043833, 4.913106107354122),
                type = FacilityType.TOILET
            ),
            Facility(
                name = "Toiletten Kleine- Zoogdierenhuis",
                location = GeoPoint(52.36627479964185, 4.91585671376807),
                type = FacilityType.TOILET,
            ),
            Facility(
                name = "Toiletten Volharding",
                location = GeoPoint(52.36543995203539, 4.918201533332839),
                type = FacilityType.TOILET
            ),
            Facility(
                name = "Toiletten Zeeleeuwen",
                location = GeoPoint(52.36522662695254, 4.919898717787735),
                type = FacilityType.TOILET,
            ),
            Facility(
                name = "Toiletten Waterkant",
                location = GeoPoint(52.36657985892185, 4.918904272088719),
                type = FacilityType.TOILET
            ),
            Facility(
                name = "Planetariumcafé",
                location = GeoPoint(52.367432528057186, 4.913190882408286),
                type = FacilityType.RESTAURANT
            ),
            Facility(
                name = "Café-restaurant de Plantage",
                location = GeoPoint(52.366772877414114, 4.912487582911223),
                type = FacilityType.RESTAURANT
            ),
            Facility(
                name = "Het Kleine Lokaal",
                location = GeoPoint(52.36616068388264, 4.913438156865028),
                type = FacilityType.RESTAURANT
            ),
            Facility(
                name = "Duivenhuis",
                location = GeoPoint(52.36564937593914, 4.916121358089221),
                type = FacilityType.RESTAURANT
            ),
            Facility(
                name = "De Waterkant",
                location = GeoPoint(52.36662081755544, 4.918938036153047),
                type = FacilityType.RESTAURANT
            )
        )

        facilityList.forEach { facility ->
            facilityRepository.addFacility(facility)
        }
    }
}