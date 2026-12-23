package com.example.fast_image_compress

import java.io.OutputStream
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertNull

internal class CompressToFitTest {
  private val attempts = mutableListOf<Int>()

  // Stands in for Bitmap.compress: writes sizes[quality] bytes, each holding the quality used
  private fun encoder(sizes: Map<Int, Int>): (Int, OutputStream) -> Unit = { quality, stream ->
    attempts.add(quality)
    stream.write(encoded(sizes.getValue(quality), quality))
  }

  private fun encoded(size: Int, quality: Int) = ByteArray(size) { quality.toByte() }

  @Test
  fun returnsFirstAttemptWhenItFits() {
    val result = compressToFit(100, 80, encoder(mapOf(80 to 90)))

    assertContentEquals(encoded(90, 80), result)
    assertEquals(listOf(80), attempts)
  }

  @Test
  fun returnsOnlyTheFirstRetryThatFits() {
    val sizes =
      mapOf(80 to 120, 70 to 95, 60 to 80, 50 to 70, 40 to 60, 30 to 50, 20 to 38, 10 to 25)
    val result = compressToFit(100, 80, encoder(sizes))

    assertContentEquals(encoded(95, 70), result)
    assertEquals(listOf(80, 70), attempts)
  }

  @Test
  fun returnsResultThatFitsOnlyAtLowestQuality() {
    val result = compressToFit(100, 30, encoder(mapOf(30 to 140, 20 to 120, 10 to 99)))

    assertContentEquals(encoded(99, 10), result)
  }

  @Test
  fun returnsNullWhenNoQualityFits() {
    val result = compressToFit(100, 30, encoder(mapOf(30 to 140, 20 to 130, 10 to 120)))

    assertNull(result)
    assertEquals(listOf(30, 20, 10), attempts)
  }
}
