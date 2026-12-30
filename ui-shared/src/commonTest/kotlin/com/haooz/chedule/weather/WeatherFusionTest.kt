package com.haooz.chedule.weather

import com.haooz.chedule.i18n.AppLanguage
import com.haooz.chedule.i18n.LanguagePref
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * 天气数据层的纯逻辑回归测试。
 *
 * 两条异常输入回归：`chinaWeatherText("0")` 不能被 `trimStart('0')` 吃成空串；
 * `parseIsoEpochSec` 要能吃下 Open-Meteo 无秒无时区的日出时间。
 */
class WeatherFusionTest {

    @Test
    fun codeZeroIsSunnyNotEmpty() {
        assertEquals("晴", chinaWeatherText("0"))
        assertEquals("晴", chinaWeatherText("00"))
        assertEquals("晴", chinaWeatherText("d00"))
        assertEquals("多云", chinaWeatherText("1"))
        assertEquals("雾", chinaWeatherText("d18"))
        assertEquals("", chinaWeatherText(null))
        assertEquals("", chinaWeatherText(""))
    }

    @Test
    fun isoWithoutSecondsOrOffsetIsParsable() {
        // 2026-11-04T06:46 +08:00 → 纪元秒，用它与「带秒带偏移」的写法对齐
        val short = parseIsoEpochSec("2026-11-04T06:46")
        val full = parseIsoEpochSec("2026-11-04T06:46:00+08:00")
        assertEquals(full, short)
        assertEquals("06:46", clockOf("2026-11-04T06:46:00+08:00"))
        // 时区必须真的生效：东八区的 06:46 比 UTC 的 06:46 早 8 小时
        val utc = parseIsoEpochSec("2026-11-04T06:46:00Z")
        assertEquals(-8 * 3600L, full!! - utc!!)
        assertNull(parseIsoEpochSec("nope"))
    }

    @Test
    fun civilDateRoundTrip() {
        val days = daysFromCivil(2026, 11, 4)
        assertEquals(Triple(2026, 11, 4), civilFromDays(days))
        // 1970-01-01 是周四（index 4）
        assertEquals(4, weekdayIndex("1970-01-01"))
        assertEquals("2026-11-04", localDateKey(days * 86_400L, 0))
        // 跨零点：UTC 23:30 在东八区已经是第二天
        assertEquals("2026-11-05", localDateKey(days * 86_400L + 23 * 3600L + 1800L, 28_800))
    }

    @Test
    fun weightedMedianIgnoresTheOutlier() {
        // 三个源：两个说 10 度，一个抽风说 30 度 —— 中位数必须站在 10 这边
        assertEquals(10.0, WeatherFusion.weightedMedian(listOf(10.0 to 1.0, 10.0 to 0.8, 30.0 to 0.85)))
        // 单值直接返回
        assertEquals(7.0, WeatherFusion.weightedMedian(listOf(7.0 to 1.0)))
        assertNull(WeatherFusion.weightedMedian(emptyList()))
        // 权重悬殊时跟权重走：重的那一端胜出
        assertEquals(30.0, WeatherFusion.weightedMedian(listOf(10.0 to 0.1, 30.0 to 9.0)))
        assertTrue(WeatherFusion.weightedMedian(listOf(1.0 to 1.0, 2.0 to 1.0, 3.0 to 1.0))!! in 1.5..2.5)
    }

    @Test
    fun aqiLevelsFollowChineseBreakpoints() {
        AppLanguage.init(LanguagePref.ZH)
        assertEquals("优", aqiLevel(30))
        assertEquals("良", aqiLevel(100))
        assertEquals("轻度污染", aqiLevel(120))
        assertEquals("重度污染", aqiLevel(280))
        assertEquals("", aqiLevel(null))
    }

    @Test
    fun windHelpersDegradeQuietly() {
        AppLanguage.init(LanguagePref.ZH)
        assertEquals("北风", windDirFromDeg(0.0))
        assertEquals("东风", windDirFromDeg(90.0))
        assertEquals("南风", windDirFromDeg(180.0))
        assertEquals("西风", windDirFromDeg(270.0))
        // 超界角度要归一，不能数组越界
        assertEquals("北风", windDirFromDeg(720.0))
        assertEquals("", windDirFromDeg(null))
        assertEquals("静风", windPowerFromKmh(0.4))
        assertEquals("3级", windPowerFromKmh(15.0))
    }

    @Test
    fun windDisplayLocalizesInThaiAndEnglish() {
        val previous = AppLanguage.pref
        try {
            AppLanguage.init(LanguagePref.TH)
            assertEquals("ลมเหนือ", windDirDisplay("北风"))
            assertEquals("ลมตะวันออกเฉียงเหนือ", windDirDisplay("东北风"))
            assertEquals("ลมตะวันออก", windDirDisplay("东风"))
            assertEquals("ลมตะวันออกเฉียงใต้", windDirDisplay("东南风"))
            assertEquals("ลมใต้", windDirDisplay("南风"))
            assertEquals("ลมตะวันตกเฉียงใต้", windDirDisplay("西南风"))
            assertEquals("ลมตะวันตก", windDirDisplay("西风"))
            assertEquals("ลมตะวันตกเฉียงเหนือ", windDirDisplay("西北风"))
            assertEquals("ลมสงบ", windDirDisplay("静风"))
            assertEquals("ลมสงบ", windDirDisplay("无风"))
            assertEquals("ทิศลมไม่แน่นอน", windDirDisplay("无持续风向"))
            assertEquals("ลมหมุน", windDirDisplay("旋转风"))
            assertEquals("ลมสงบ", windPowerDisplay("静风"))
            assertEquals("ลมสงบ", windPowerDisplay("无风"))
            assertEquals("ลมอ่อน", windPowerDisplay("微风"))
            assertEquals("ระดับ 3", windPowerDisplay("3级"))
            assertEquals("ระดับ 4-5", windPowerDisplay("4-5级"))

            AppLanguage.init(LanguagePref.EN)
            assertEquals("N Wind", windDirDisplay("北风"))
            assertEquals("NE Wind", windDirDisplay("东北风"))
            assertEquals("E Wind", windDirDisplay("东风"))
            assertEquals("SE Wind", windDirDisplay("东南风"))
            assertEquals("S Wind", windDirDisplay("南风"))
            assertEquals("SW Wind", windDirDisplay("西南风"))
            assertEquals("W Wind", windDirDisplay("西风"))
            assertEquals("NW Wind", windDirDisplay("西北风"))
            assertEquals("Calm", windDirDisplay("静风"))
            assertEquals("Calm", windDirDisplay("无风"))
            assertEquals("Variable Wind", windDirDisplay("无持续风向"))
            assertEquals("Swirling Wind", windDirDisplay("旋转风"))
            assertEquals("Calm", windPowerDisplay("静风"))
            assertEquals("Light Breeze", windPowerDisplay("微风"))
            assertEquals("Force 3", windPowerDisplay("3级"))

            // Raw Chinese keys remain intact for compass angle lookup.
            assertEquals(0, windDegFromName("北风"))
            assertEquals(45, windDegFromName("东北风"))
            assertEquals(225, windDegFromName("西南风"))
        } finally {
            AppLanguage.init(previous)
        }
    }

    @Test
    fun mergePreservesSourceUtcOffsetForThailand() {
        val place = WeatherPlace(latitude = 13.7563, longitude = 100.5018, name = "Bangkok")
        // 2026-11-03 17:59:00 UTC -> 00:59 in UTC+7 (25_200), 01:59 in UTC+8 (28_800)
        val nowEpoch = daysFromCivil(2026, 11, 3) * 86_400L + 17 * 3600L + 59 * 60L
        val srcTh = SourceData(
            id = "OPEN-METEO",
            label = "Open-Meteo",
            weight = 0.85,
            now = WeatherNow(tempC = 28.0),
            utcOffsetSec = 25_200,
        )
        val mergedTh = WeatherFusion.merge(place, listOf(srcTh), nowEpoch, nowEpoch * 1000L)
        assertEquals(25_200, mergedTh?.utcOffsetSec)
        assertEquals("00:59", localHourMinute(nowEpoch, mergedTh!!.utcOffsetSec))

        val srcNoOffset = srcTh.copy(utcOffsetSec = null)
        val mergedFallback = WeatherFusion.merge(place, listOf(srcNoOffset), nowEpoch, nowEpoch * 1000L)
        assertEquals(28_800, mergedFallback?.utcOffsetSec)
        assertEquals("01:59", localHourMinute(nowEpoch, mergedFallback!!.utcOffsetSec))
    }
}
