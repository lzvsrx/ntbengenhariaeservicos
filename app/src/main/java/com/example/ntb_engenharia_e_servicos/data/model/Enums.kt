package com.example.ntb_engenharia_e_servicos.data.model

enum class FluidoType(val description: String) {
    NITROGENIO("Nitrogênio"),
    ARGONIO("Argônio"),
    CO2("CO2"),
    GLP("GLP"),
    GAS_NATURAL("Gás Natural"),
    AR_COMPRIMIDO("Ar Comprimido"),
    OXIGENIO("Oxigênio")
}

enum class DiametroRoscaType(val description: String) {
    QUARTO_QUARTO("1/4×1/4"),
    MEIA_MEIA("1/2×1/2"),
    TRES_QUARTOS_UM("3/4×1\""),
    UM_DOIS("1\"×2"),
    UM_UM_E_MEIO("1\"×1 1/2"),
    DOIS_TRES("2×3"),
    TRES_QUATRO("3×4"),
    QUATRO("4\"")
}

enum class MaterialType(val description: String) {
    BRONZE("Bronze"),
    INOX("Inox"),
    ACO_CARBONO("Aço Carbono")
}

enum class EquipamentoType(val description: String) {
    VALVULA_DE_SEGURANCA("Válvula de Segurança"),
    MANOMETRO("Manômetro"),
    PRESSOSTATO("Pressostato"),
    INDICADOR_DE_NIVEL("Indicador de Nível"),
    TRANSMISSOR_DE_TEMPERATURA("Transmissor de Temperatura"),
    TRANSMISSOR_DE_PRESSAO("Transmissor de Pressão"),
    TRANSMISSOR_E_PRESSOSTATO("Transmissor e Pressostato"),
    TERMOSTATO("Termostato"),
    MANOVACUOMETRO("Manovacuômetro")
}

enum class UnidadePressaoType(val description: String) {
    BAR("bar"),
    PSI("psi"),
    KGF_CM2("kgf/cm²"),
    MPA("Mpa"),
    KPA("Kpa")
}