package model

class Livre(var titre: String, var auteur: String, var nbPages: Int) {

    init{
        this.titre = titre
        this.auteur = auteur
        this.nbPages = nbPages
        println("Livre saisi")
    }

    constructor(titre: String, auteur:String): this(titre, auteur, 100){
        this.titre = titre
        this.auteur = auteur
    }

    fun description(): String{
        return "Le livre $titre écrit par $auteur contient $nbPages pages"
    }

}