package com.example.codingexercice01


fun main() {
    // Créer la map associant chaque promotion à son nombre d'étudiants
    // On utilise mutableMapOf() pour pouvoir la modifier ensuite (standard Kotlin)
    val promotions: MutableMap<String, Int> = mutableMapOf(
        "L1Info" to 350,
        "L2Info" to 200,
        "L3Info" to 100
    )

    // Modifier la map pour ajouter M1Info (50) et M2Info (35)
    promotions["M1Info"] = 50
    promotions["M2Info"] = 35
    // Alternative Kotlin : promotions.putAll(mapOf("M1Info" to 50, "M2Info" to 35))

    // Créer une liste contenant les clés et une autre contenant les valeurs
    val listeCles: List<String> = promotions.keys.toList()
    val listeValeurs: List<Int> = promotions.values.toList()

    // Afficher l'ensemble des clés et l'ensemble des valeurs de la Map
    println("Ensemble des clés : ${promotions.keys}")
    println("Ensemble des valeurs : ${promotions.values}")

    // Afficher le nombre d'items (paires clé-valeur) que contient la Map
    println("Nombre d'items dans la Map : ${promotions.size}")

    // Afficher le nombre d'éléments des clés et des valeurs
    println("Nombre d'éléments (clés) : ${promotions.keys.size}")
    println("Nombre d'éléments (valeurs) : ${promotions.values.size}")
}