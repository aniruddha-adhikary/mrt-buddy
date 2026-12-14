package net.adhikary.mrtbuddy.nfc.service

import androidx.compose.runtime.Composable
import mrtbuddy.composeapp.generated.resources.Res
import mrtbuddy.composeapp.generated.resources.agargaon
import mrtbuddy.composeapp.generated.resources.bangladeshSecretariat
import mrtbuddy.composeapp.generated.resources.bijoySarani
import mrtbuddy.composeapp.generated.resources.dhakaUniversity
import mrtbuddy.composeapp.generated.resources.farmgate
import mrtbuddy.composeapp.generated.resources.kamalapur
import mrtbuddy.composeapp.generated.resources.karwanBazar
import mrtbuddy.composeapp.generated.resources.kazipara
import mrtbuddy.composeapp.generated.resources.mirpur10
import mrtbuddy.composeapp.generated.resources.mirpur11
import mrtbuddy.composeapp.generated.resources.motijheel
import mrtbuddy.composeapp.generated.resources.pallabi
import mrtbuddy.composeapp.generated.resources.shahbagh
import mrtbuddy.composeapp.generated.resources.shewrapara
import mrtbuddy.composeapp.generated.resources.uttaraCenter
import mrtbuddy.composeapp.generated.resources.uttaraNorth
import mrtbuddy.composeapp.generated.resources.uttaraSouth
import net.adhikary.mrtbuddy.model.TransactionType
import org.jetbrains.compose.resources.stringResource

object StationService {
    private val metroStations =
        mapOf(
            10 to "Motijheel",
            20 to "Bangladesh Secretariat",
            25 to "Dhaka University",
            30 to "Shahbagh",
            35 to "Karwan Bazar",
            40 to "Farmgate",
            45 to "Bijoy Sarani",
            50 to "Agargaon",
            55 to "Shewrapara",
            60 to "Kazipara",
            65 to "Mirpur 10",
            70 to "Mirpur 11",
            75 to "Pallabi",
            80 to "Uttara South",
            85 to "Uttara Center",
            90 to "Uttara North",
        )

    // Codes 10 and 25 are shared with metro stations, so bus lookups must not use the metro map.
    private val hatirjheelBusStations =
        mapOf(
            10 to "Modhubag (HJ)",
            13 to "Mohanagar (HJ)",
            16 to "Rampura (HJ)",
            17 to "Badda (HJ)",
            19 to "Police Plaza (HJ)",
            22 to "Kunipara (HJ)",
            25 to "Bou Bazar (HJ)",
            28 to "FDC (HJ)",
        )

    /**
     * Resolves a station code to a name. Bus headers use only the Hatirjheel map; every other
     * type tries metro first, then Hatirjheel for codes the metro does not use.
     */
    fun getStationName(
        code: Int,
        type: TransactionType = TransactionType.CommuteUnknown,
    ): String {
        val isHatirjheelBus =
            type == TransactionType.CommuteHatirjheelBusStart || type == TransactionType.CommuteHatirjheelBusEnd
        val name =
            if (isHatirjheelBus) {
                hatirjheelBusStations[code]
            } else {
                metroStations[code] ?: hatirjheelBusStations[code]
            }
        return name ?: "Unknown ($code)"
    }

    @Composable
    fun translate(stationName: String): String {
        return when (stationName) {
            "Kamalapur" -> stringResource(Res.string.kamalapur)
            "Motijheel" -> stringResource(Res.string.motijheel)
            "Bangladesh Secretariat" -> stringResource(Res.string.bangladeshSecretariat)
            "Dhaka University" -> stringResource(Res.string.dhakaUniversity)
            "Shahbagh" -> stringResource(Res.string.shahbagh)
            "Karwan Bazar" -> stringResource(Res.string.karwanBazar)
            "Farmgate" -> stringResource(Res.string.farmgate)
            "Bijoy Sarani" -> stringResource(Res.string.bijoySarani)
            "Agargaon" -> stringResource(Res.string.agargaon)
            "Shewrapara" -> stringResource(Res.string.shewrapara)
            "Kazipara" -> stringResource(Res.string.kazipara)
            "Mirpur 10" -> stringResource(Res.string.mirpur10)
            "Mirpur-10" -> stringResource(Res.string.mirpur10)
            "Mirpur 11" -> stringResource(Res.string.mirpur11)
            "Mirpur-11" -> stringResource(Res.string.mirpur11)
            "Pallabi" -> stringResource(Res.string.pallabi)
            "Uttara South" -> stringResource(Res.string.uttaraSouth)
            "Uttara Center" -> stringResource(Res.string.uttaraCenter)
            "Uttara North" -> stringResource(Res.string.uttaraNorth)
            else -> stationName
        }
    }
}
