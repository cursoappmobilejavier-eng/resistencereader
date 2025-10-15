package com.example.resistencereader.models

// El enum para los códigos de color.
enum class ColorCode(val colorName: String, val value: Int) {
    BLACK("Negro", 0),
    BROWN("Marrón", 1),
    RED("Rojo", 2),
    ORANGE("Naranja", 3),
    YELLOW("Amarillo", 4),
    GREEN("Verde", 5),
    BLUE("Azul", 6),
    VIOLET("Violeta", 7),
    GREY("Gris", 8),
    WHITE("Blanco", 9)
}

// La función que realiza el cálculo. No depende de Android ni de Compose.
fun calcularResistencia(banda1: ColorCode, banda2: ColorCode, multiplicador: ColorCode): String {
    // Validar que las bandas no sean para tolerancia (simplificación)
    if (banda1.value > 9 || banda2.value > 9 || multiplicador.value > 9) {
        return "Color no válido para esta banda"
    }

    val valor = ((banda1.value * 10) + banda2.value) * Math.pow(10.0, multiplicador.value.toDouble())

    // Formatear el resultado para que sea más legible (kΩ, MΩ)
    return when {
        valor >= 1_000_000 -> String.format("%.1f MΩ", valor / 1_000_000.0)
        valor >= 1_000 -> String.format("%.1f kΩ", valor / 1_000.0)
        else -> String.format("%d Ω", valor.toInt())
    }
}
