package com.example.ntb_engenharia_e_servicos.data.model

import com.google.firebase.firestore.DocumentId

import java.util.Date

data class Empresa(
    @DocumentId val id: String = "",
    val userId: String = "",
    val nome: String = "",
    val cnpj: String = "",
    val endereco: String = "",
    val bairro: String = "",
    val cidade: String = "",
    val estado: String = "",
    val cep: String = "",
    val telefone: String = "",
    val email: String = "",
    val createdAt: Date = Date(),
    val updatedAt: Date = Date()
)