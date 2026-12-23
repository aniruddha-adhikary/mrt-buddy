package net.adhikary.mrtbuddy.data.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class FareCalculatorTest {
    private fun fare(
        from: String,
        to: String,
    ): Int =
        FareCalculator.calculateFare(
            assertNotNull(FareCalculator.getStation(from)),
            assertNotNull(FareCalculator.getStation(to)),
        )

    @Test
    fun shahbaghFaresMatchOfficialChart() {
        assertEquals(80, fare("Uttara North", "Shahbagh"))
        assertEquals(80, fare("Uttara Center", "Shahbagh"))
        assertEquals(70, fare("Uttara South", "Shahbagh"))
        assertEquals(60, fare("Pallabi", "Shahbagh"))
        assertEquals(50, fare("Mirpur 11", "Shahbagh"))
        assertEquals(50, fare("Mirpur 10", "Shahbagh"))
    }

    @Test
    fun faresAreSymmetric() {
        val stations = FareCalculator.getAllStations()
        for (from in stations) {
            for (to in stations) {
                assertEquals(
                    FareCalculator.calculateFare(from, to),
                    FareCalculator.calculateFare(to, from),
                    "${from.name} <-> ${to.name}",
                )
            }
        }
    }

    @Test
    fun faresNeverDecreaseWithDistance() {
        val stations = FareCalculator.getAllStations()
        for (from in stations) {
            val outward = stations.drop(from.id).map { FareCalculator.calculateFare(from, it) }
            val back = stations.take(from.id + 1).reversed().map { FareCalculator.calculateFare(from, it) }
            assertEquals(outward.sorted(), outward, "from ${from.name} towards Kamalapur")
            assertEquals(back.sorted(), back, "from ${from.name} towards Uttara North")
        }
    }
}
