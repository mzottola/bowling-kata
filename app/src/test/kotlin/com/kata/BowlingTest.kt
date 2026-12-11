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

    // 10, 3, 4, puis 16 × 0	24	Frame d'un seul lancer, bonus des 2 suivants
    @Test
    fun `should result to score 24 when rolling a strike`() {
        val bowlingGame = BowlingGame()
        bowlingGame.roll(10)
        bowlingGame.roll(3)
        bowlingGame.roll(4)
        (5..20).forEach {
            bowlingGame.roll(0)
        }
        Assertions.assertThat(bowlingGame.score()).isEqualTo(24)
    }

//     Partie parfaite	12 × 10	300	Lancers bonus de la 10e frame
    @Test
    fun `should result to score 300 when perfect game`() {
        val bowlingGame = BowlingGame()
        (1..12).forEach {
            bowlingGame.roll(10)
        }
        Assertions.assertThat(bowlingGame.score()).isEqualTo(300)
    }
}
