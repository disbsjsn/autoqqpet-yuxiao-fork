package io.github.juwanhwang.autoqqpet.pet

/**
 * QQ等级加速计算器（鱼小 fork 新增）。
 * 按腾讯官方规则（vip.qq.com 等级加速页）：
 * 基础是在线 2 小时 = 1 个活跃天，会员按倍率加速；
 * 超级会员当日设置移动在线，或手机QQ连续在线 6 小时，再 +1.0 个基础活跃天。
 * 注意：活跃天由腾讯服务器按在线时长 + 会员倍率结算，模块不能直接改活跃天，
 * 这里只做计算和每日提醒，保活服务保持 QQ 在线是加速成立的前提。
 */
object QqLevel {
    val VIP_LEVELS: List<Pair<String, Double>> = listOf(
        "普通" to 1.0,
        "VIP1" to 1.2, "VIP2" to 1.4, "VIP3" to 1.5, "VIP6" to 1.7, "VIP7" to 1.9,
        "SVIP1" to 1.4, "SVIP3" to 1.7, "SVIP6" to 1.9, "SVIP8" to 2.2,
        "SVIP10" to 2.9, "SVIP10三星" to 3.9,
        "年费SVIP8" to 3.0, "年费SVIP10三星" to 4.5,
    )
    val VIP_NAMES: List<String> = VIP_LEVELS.map { it.first }

    fun multiplier(vip: String): Double =
        VIP_LEVELS.firstOrNull { it.first == vip }?.second ?: 1.0

    /** 今天在线满 2 小时能拿多少活跃天（未满 2 小时为 0）。 */
    fun dailyActiveDays(vip: String, svipMobileOnline: Boolean = false): Double {
        var days = 1.0 * multiplier(vip)
        if (svipMobileOnline && vip.startsWith("SVIP")) days += 1.0
        return (days * 10).toInt() / 10.0
    }

    fun summary(vip: String, svipMobileOnline: Boolean = false): String =
        "今天在线满 2 小时可得 ${dailyActiveDays(vip, svipMobileOnline)} 个活跃天（$vip ${multiplier(vip)}倍" +
            (if (svipMobileOnline) " + 移动在线 1.0 天" else "") + "）"
}
