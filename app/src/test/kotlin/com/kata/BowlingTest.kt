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

    @Test
    fun `should result to score 20 when rolling only 1s`() {
        val bowlingGame = BowlingGame()
        (1..20).forEach {
            bowlingGame.roll(1)
        }
        Assertions.assertThat(bowlingGame.score()).isEqualTo(20)
    }

    @Test
    fun `should result to score 16 when rolling rolling a spare `() {
        val bowlingGame = BowlingGame()
        bowlingGame.roll(5)
        bowlingGame.roll(5)
        bowlingGame.roll(3)
        (4..20).forEach {
            bowlingGame.roll(0)
        }
        Assertions.assertThat(bowlingGame.score()).isEqualTo(16)
    }
}
