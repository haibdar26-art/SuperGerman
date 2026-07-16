package com.supergerman.fluency.domain.srs

import com.supergerman.fluency.data.entities.SrsRecordEntity
import kotlin.math.max

/**
 * SuperMemo 2 (SM-2) Spaced Repetition Algorithm Implementation.
 * Calculates next review interval, ease factor, and due timestamp.
 */
object Sm2Algorithm {

    /**
     * @param record Current SRS record state
     * @param quality Quality rating score:
     *   5 - Perfect response
     *   4 - Correct response after hesitation
     *   3 - Correct response recalled with difficulty
     *   2 - Incorrect response; where correct answer seemed easy to recall
     *   1 - Incorrect response; remembered correct answer upon seeing
     *   0 - Complete blackout
     */
    fun calculateNextState(record: SrsRecordEntity, quality: Int): SrsRecordEntity {
        val q = quality.coerceIn(0, 5)

        var newEaseFactor = record.easeFactor + (0.1f - (5 - q) * (0.08f + (5 - q) * 0.02f))
        if (newEaseFactor < 1.3f) {
            newEaseFactor = 1.3f
        }

        val newRepetitions: Int
        val newIntervalDays: Int

        if (q >= 3) {
            // Correct response
            newRepetitions = record.repetitions + 1
            newIntervalDays = when (newRepetitions) {
                1 -> 1
                2 -> 6
                else -> (record.intervalDays * newEaseFactor).toInt()
            }
        } else {
            // Incorrect response -> Reset interval
            newRepetitions = 0
            newIntervalDays = 1
        }

        val nextReviewMs = System.currentTimeMillis() + (newIntervalDays * 24L * 60L * 60L * 1000L)
        val status = when {
            newRepetitions >= 5 -> "MASTERED"
            newRepetitions > 0 -> "LEARNING"
            else -> "NEW"
        }

        return record.copy(
            intervalDays = newIntervalDays,
            easeFactor = newEaseFactor,
            repetitions = newRepetitions,
            nextReviewTimestamp = nextReviewMs,
            status = status
        )
    }
}
