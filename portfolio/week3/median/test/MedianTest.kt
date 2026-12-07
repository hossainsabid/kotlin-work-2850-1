// COMP2850 Portfolio: Week 3
// Tests for median()

import io.kotest.core.spec.style.FreeSpec
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.floats.plusOrMinus
import tolerance

const val tolerance = 0.000001f

@Suppress("Unused")
class MedianTest : FreeSpec({
    "Exception when size=0" {
        shouldThrow<IllegalArgumentException> {
            median(listOf())
        }
    }

    // Write four more tests here
    "Median when size=1" {
        val data = listOf(3.0f)
        val result = median(data)
        result shouldBe(3.0f plusOrMinus tolerance)
    }
    
    "Median when size=2" {
        val data = listOf(3.0f, 2.0f)
        val result = median(data)
        result shouldBe(2.5f plusOrMinus tolerance)
    }
    
    "Median when size=3" {
        val data = listOf(5.7f, 4.0f, 7.5f)
        val result = median(data)
        result shouldBe(5.7f plusOrMinus tolerance)
    }
    
    "Median when size=4"{
        val data = listOf(3.0f, 2.4f, 5.0f, 7.0f)
        val result = median(data)
        result shouldBe(4.0f plusOrMinus tolerance)
    }
    
})
