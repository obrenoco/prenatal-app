package com.prenatal.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.prenatal.app.model.Consulta
import com.prenatal.app.model.Gestante
import com.prenatal.app.repository.GestanteRepository

class GestanteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = GestanteRepository(application)

    private val _gestantes = MutableLiveData<List<Gestante>>()
    val gestantes: LiveData<List<Gestante>> = _gestantes

    private val _gestanteSelecionada = MutableLiveData<Gestante?>()
    val gestanteSelecionada: LiveData<Gestante?> = _gestanteSelecionada

    init {
        carregarGestantes()
    }

    fun carregarGestantes() {
        val lista = repository.getAll().sortedWith(
            compareBy<Gestante> { it.dataProximoRetorno }.thenBy { it.nome }
        )
        _gestantes.value = lista
    }

    fun selecionar(id: String) {
        _gestanteSelecionada.value = repository.getById(id)
    }

    fun salvar(gestante: Gestante) {
        repository.save(gestante)
        carregarGestantes()
    }

    fun excluir(id: String) {
        repository.delete(id)
        carregarGestantes()
    }

    fun registrarConsulta(gestanteId: String, consulta: Consulta) {
        repository.addConsulta(gestanteId, consulta)
        _gestanteSelecionada.value = repository.getById(gestanteId)
        carregarGestantes()
    }
}
