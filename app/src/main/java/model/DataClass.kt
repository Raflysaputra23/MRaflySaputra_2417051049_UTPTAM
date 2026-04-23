package model

import androidx.annotation.DrawableRes

data class DataClass(
    val judul: String,
    val deskripsi: String,
    @DrawableRes val image: Int
)
