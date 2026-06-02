package com.prenatal.app.repository

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.prenatal.app.model.Consulta
import com.prenatal.app.model.Gestante

class GestanteRepository(context: Context) {

    private val prefs = context.getSharedPreferences("prenatal_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val KEY = "gestantes"

    fun getAll(): List<Gestante> {
        val json = prefs.getString(KEY, null) ?: return emptyList()
        val type = object : TypeToken<List<Gestante>>() {}.type
        return gson.fromJson(json, type)
    }

    fun getById(id: String): Gestante? {
        return getAll().find { it.id == id }
    }

    fun save(gestante: Gestante) {
        val lista = getAll().toMutableList()
        val index = lista.indexOfFirst { it.id == gestante.id }
        if (index >= 0) lista[index] = gestante else lista.add(gestante)
        persist(lista)
    }

    fun delete(id: String) {
        val lista = getAll().toMutableList()
        lista.removeAll { it.id == id }
        persist(lista)
    }

    fun addConsulta(gestanteId: String, consulta: Consulta) {
        val gestante = getById(gestanteId) ?: return
        val novasConsultas = gestante.historicoConsultas.toMutableList()
        novasConsultas.add(0, consulta)
        val atualizada = gestante.copy(
            semanaGestacional = consulta.semana,
            dataUltimaConsulta = consulta.data,
            dataProximoRetorno = consulta.proximoRetorno,
            observacoes = consulta.observacoes,
            historicoConsultas = novasConsultas
        )
        save(atualizada)
    }

    private fun persist(lista: List<Gestante>) {
        prefs.edit().putString(KEY, gson.toJson(lista)).apply()
    }
}
