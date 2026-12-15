package com.haooz.chedule.wearable

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Unit tests for UTF-8 safe chunking in [WatchPayload.splitIntoUtf8Chunks]. */
class WatchPayloadChunkTest {

    @Test
    fun splitIntoUtf8Chunks_preservesThaiAndSurrogatePairsWithinByteLimit() {
        val sample = buildString {
            repeat(600) { idx ->
                append("การเขียนโปรแกรมเชิงวัตถุ #$idx 📚 ")
            }
        }
        val maxBytes = 1024
        val chunks = WatchPayload.splitIntoUtf8Chunks(sample, maxChunkBytes = maxBytes)

        assertTrue("Expected multiple chunks for ${sample.toByteArray(Charsets.UTF_8).size} bytes", chunks.size > 1)
        for (chunk in chunks) {
            val byteLen = chunk.toByteArray(Charsets.UTF_8).size
            assertTrue("Chunk byte length $byteLen exceeded limit $maxBytes", byteLen <= maxBytes)
            assertTrue("Chunk must not end with lone high surrogate", !Character.isHighSurrogate(chunk.last()))
            assertTrue("Chunk must not start with lone low surrogate", !Character.isLowSurrogate(chunk.first()))
        }
        assertEquals(sample, chunks.joinToString(""))
    }

    @Test
    fun splitIntoUtf8Chunks_handlesEmptyAndSmallPayloads() {
        assertEquals(listOf(""), WatchPayload.splitIntoUtf8Chunks(""))
        assertEquals(listOf("{\"ok\":true}"), WatchPayload.splitIntoUtf8Chunks("{\"ok\":true}", maxChunkBytes = 512))
    }
}
