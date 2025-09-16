package model

import model.Livre

fun main() {

    var livre1 = Livre("Les trois Mousquetaires", "Alexandre Dumas", 328)
    println(livre1.description())

    var livre2 = Livre("Germinal", "Zola")
    println(livre2.description())
}