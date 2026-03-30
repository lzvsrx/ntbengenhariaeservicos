package com.example.ntb_engenharia_e_servicos.data.model

data class Identificacao(
    val os: String = "",
    val nLaudo: String = "",
    val nCertificado: String = "",
    val data: String = "",
    val cliente: String = "",
    val tag: String = "",
    val equipamento: String = "",
    val proximaCalibracao: String = ""
)

data class DadosValvula(
    val fabricante: String = "",
    val modelo: String = "",
    val nSerie: String = "",
    val diametroNominal: String = "",
    val material: String = "",
    val fluido: String = "",
    val pAbertura: String = "",
    val pTeste: String = "",
    val contrapressao: String = "",
    val temperatura: String = ""
)