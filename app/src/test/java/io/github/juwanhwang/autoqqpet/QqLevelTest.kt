package io.github.juwanhwang.autoqqpet

import io.github.juwanhwang.autoqqpet.pet.QqLevel
import org.junit.Assert.assertEquals
import org.junit.Test

class QqLevelTest {
    @Test fun multipliers() {
        assertEquals(1.0, QqLevel.multiplier("普通"), 0.001)
        assertEquals(1.2, QqLevel.multiplier("VIP1"), 0.001)
        assertEquals(1.5, QqLevel.multiplier("VIP3"), 0.001)
        assertEquals(1.7, QqLevel.multiplier("SVIP3"), 0.001)
        assertEquals(3.9, QqLevel.multiplier("SVIP10三星"), 0.001)
        assertEquals(4.5, QqLevel.multiplier("年费SVIP10三星"), 0.001)
        assertEquals(1.0, QqLevel.multiplier("不存在"), 0.001)
    }

    @Test fun dailyDays() {
        assertEquals(1.0, QqLevel.dailyActiveDays("普通"), 0.001)
        assertEquals(1.7, QqLevel.dailyActiveDays("SVIP3"), 0.001)
        assertEquals(2.7, QqLevel.dailyActiveDays("SVIP3", true), 0.001)
        // 普通会员设移动在线不加分，只有 SVIP 才加
        assertEquals(1.0, QqLevel.dailyActiveDays("普通", true), 0.001)
    }
}
