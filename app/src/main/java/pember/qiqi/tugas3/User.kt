package pember.qiqi.tugas3

import java.io.Serializable

data class User(
    val nama: String,
    val nim: String,
    val prodi: String,
    val gender: String,
    val hobi: String
) : Serializable