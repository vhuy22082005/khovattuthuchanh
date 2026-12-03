package com.example.qckt02_khovttthchnh

fun String.chuanHoaTen_2108(): String = trim()

fun String.vietTatTen_2108(): String =
    trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        .joinToString("") { it.first().uppercaseChar().toString() }

object QuyTacVatTu_2108 {
    fun taoMaVatTu_2108(soThuTu: Int): String = "VT$soThuTu"

    fun phanLoai_2108(soLuong: Int): String = when (soLuong) {
        in 1..3 -> "Tồn ít"
        in 4..6 -> "Tồn vừa"
        in 7..9 -> "Tồn nhiều"
        else -> "Không hợp lệ"
    }
}