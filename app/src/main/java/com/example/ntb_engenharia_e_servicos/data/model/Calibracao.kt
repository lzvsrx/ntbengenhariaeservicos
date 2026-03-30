package com.example.ntb_engenharia_e_servicos.data.model

data class DadosCalibracao(
    val pAberturaCalibrada: String = "",
    val pFechamento: String = ""
)

data class Resultados(
    val vazamento: String = "",
    val hermeticidade: String = ""
)