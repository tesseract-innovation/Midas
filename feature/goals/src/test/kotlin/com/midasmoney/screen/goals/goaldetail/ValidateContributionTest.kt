package com.midasmoney.screen.goals.goaldetail

import com.midasmoney.core.domain.model.Goal
import com.midasmoney.core.domain.model.IconModel
import com.midasmoney.core.domain.model.IconType
import kotlinx.datetime.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class ValidateContributionTest {
    private fun goal(
        progress: Double,
        amount: Double = 1000.0,
    ) = Goal(
        title = "title",
        description = "description",
        amount = amount,
        progress = progress,
        icon = IconModel(IconType.MONEY),
        color = 0,
        targetDate = LocalDate(2026, 12, 31),
    )

    @Test
    fun `amount within remaining is valid`() {
        assertNull(validateContribution(goal(progress = 900.0), 50.0))
    }

    @Test
    fun `amount exactly equal to remaining is valid`() {
        assertNull(validateContribution(goal(progress = 900.0), 100.0))
    }

    @Test
    fun `amount above remaining is rejected`() {
        assertNotNull(validateContribution(goal(progress = 900.0), 300.0))
    }

    @Test
    fun `contribution to a reached goal is rejected`() {
        assertNotNull(validateContribution(goal(progress = 1000.0), 1.0))
    }

    @Test
    fun `null, zero and negative amounts are rejected`() {
        assertNotNull(validateContribution(goal(progress = 0.0), null))
        assertNotNull(validateContribution(goal(progress = 0.0), 0.0))
        assertNotNull(validateContribution(goal(progress = 0.0), -10.0))
    }

    @Test
    fun `remaining amount is never negative`() {
        assertEquals(0.0, goal(progress = 1200.0).remainingAmount(), 0.0)
        assertEquals(100.0, goal(progress = 900.0).remainingAmount(), 0.0)
    }
}
