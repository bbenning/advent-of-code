package solution._2026

import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.sqrt
import kotlinx.serialization.*
import kotlinx.serialization.json.*
import util.*
import util.longs.product
import util.mapping.Coord
import util.mapping.Direction

class Day01(val input: List<String>) {
    val nums = input.map {it.toLong()}.groupingBy { it }.eachCount()

    fun solve1(): Long {
        val top3 = nums.toList().sortedByDescending { it.second }.take(3)
        val value =  top3.map { it.first }.reduceRight { lng, acc -> lng * acc }

        return value
    }

    fun solve2(): Long {
        val top3 = nums.toList().sortedByDescending { -it.second }.take(3)
        val value =  top3.map { it.first }.reduceRight { lng, acc -> lng * acc }

        return value
    }
}