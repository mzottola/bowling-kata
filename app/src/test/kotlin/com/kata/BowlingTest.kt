package com.kata

import org.assertj.core.api.Assertions
import org.junit.jupiter.api.Test

class BowlingTest {
    @Test
    fun `should result to score 0`() {
        val bowlingGame = BowlingGame()
        (1..20).forEach {
            bowlingGame.roll(0)
        }
        Assertions.assertThat(bowlingGame.score()).isZero
    }
}
