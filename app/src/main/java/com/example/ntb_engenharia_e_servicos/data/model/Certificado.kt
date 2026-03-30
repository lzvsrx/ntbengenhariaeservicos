package com.example.ntb_engenharia_e_servicos.data.model

import com.google.firebase.firestore.DocumentId

data class Certificado(
    @DocumentId val id: String = "",
    val identificacao: Identificacao = Identificacao(),
    val dadosValvula: DadosValvula = DadosValvula(),
    val dadosCalibracao: DadosCalibracao = DadosCalibracao(),
    val resultados: Resultados = Resultados(),
    val instrumentosUtilizados: InstrumentosUtilizados = InstrumentosUtilizados(),
    val observacoes: String = "",
    val controle: Controle = Controle()
)