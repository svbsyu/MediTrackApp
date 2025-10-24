package com.svbsyucorp.meditrack.entity

import java.io.Serializable

data class DetalleRegistro(
    val id: Int,
    val nomApe: String,
    val edad: Int,
    val peso: Double,
    val altura: Double,
    val presion: String,
    val comentario: String,
    val imc: Double,
    val fecha: String
) : Serializable