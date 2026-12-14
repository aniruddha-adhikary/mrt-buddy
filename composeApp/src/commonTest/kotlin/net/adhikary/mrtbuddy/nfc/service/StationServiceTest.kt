package net.adhikary.mrtbuddy.nfc.service

import net.adhikary.mrtbuddy.model.TransactionType
import kotlin.test.Test
import kotlin.test.assertEquals

class StationServiceTest {
    @Test
    fun knownMetroStations() {
        assertEquals("Motijheel", StationService.getStationName(10))
        assertEquals("Uttara North", StationService.getStationName(90))
    }

    @Test
    fun knownHatirjheelStations() {
        assertEquals("Mohanagar (HJ)", StationService.getStationName(13))
        assertEquals("FDC (HJ)", StationService.getStationName(28))
    }

    @Test
    fun unknownCodeRendersWithCodeNumber() {
        assertEquals("Unknown (200)", StationService.getStationName(200))
    }

    @Test
    fun busTransactionsResolveCodesSharedWithMetroToBusStops() {
        val busTypes = listOf(TransactionType.CommuteHatirjheelBusStart, TransactionType.CommuteHatirjheelBusEnd)

        busTypes.forEach { type ->
            assertEquals("Modhubag (HJ)", StationService.getStationName(10, type))
            assertEquals("Bou Bazar (HJ)", StationService.getStationName(25, type))
        }
    }

    @Test
    fun metroTransactionsKeepMetroNamesForSharedCodes() {
        assertEquals("Motijheel", StationService.getStationName(10, TransactionType.CommuteDhakaMetro))
        assertEquals("Dhaka University", StationService.getStationName(25, TransactionType.CommuteDhakaMetro))
    }

    @Test
    fun kuniparaResolvesForBusAndUnknownHeaders() {
        assertEquals("Kunipara (HJ)", StationService.getStationName(22, TransactionType.CommuteHatirjheelBusStart))
        assertEquals("Kunipara (HJ)", StationService.getStationName(22, TransactionType.CommuteUnknown))
    }

    @Test
    fun busTransactionsDoNotFallBackToMetroOnlyCodes() {
        assertEquals("Unknown (90)", StationService.getStationName(90, TransactionType.CommuteHatirjheelBusEnd))
    }
}
