package kakkoiichris.online

import kakkoiichris.hypergame.view.Window

fun main() {
    val window = Window<Orbz>(Orbz.WIDTH, Orbz.HEIGHT, title = "Orbz")

    window.open(Orbz)
}