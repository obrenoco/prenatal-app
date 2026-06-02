package com.prenatal.app.model

import java.util.UUID

data class Gestante(
    val id: String = UUID.randomUUID().toString(),
    val nome: String = "",
    val idade: Int = 0,
    val contato: String = "",
    val semanaGestacional: Int = 0,
    val tipoSanguineo: String = "",
    val dataUltimaConsulta: String = "",
    val dataProximoRetorno: String = "",
    val observacoes: String = "",
    val historicoConsultas: List<Consulta> = emptyList()
)

data class Consulta(
    val id: String = UUID.randomUUID().toString(),
    val data: String = "",
    val semana: Int = 0,
    val proximoRetorno: String = "",
    val observacoes: String = ""
)
