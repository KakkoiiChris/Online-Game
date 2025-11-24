package kakkoiichris.online

import kakkoiichris.hypergame.Game
import kakkoiichris.hypergame.input.Input
import kakkoiichris.hypergame.input.Key
import kakkoiichris.hypergame.media.Renderer
import kakkoiichris.hypergame.util.Time
import kakkoiichris.hypergame.util.math.Box
import kakkoiichris.hypergame.view.View
import java.awt.Color

object Orbz : Game {
    const val COUNT = 8
    const val SIZE = 50

    const val WIDTH = COUNT * SIZE
    const val HEIGHT = (COUNT + 2) * SIZE

    private val grid = Array(COUNT * COUNT) { Orb() }

    private var x = 0
    private var y = 0

    override fun init(view: View<*>) {
    }

    override fun update(
        view: View<*>,
        time: Time,
        input: Input
    ) {
        if (input.keyDown(Key.W)) y--
        if (input.keyDown(Key.S)) y++
        if (input.keyDown(Key.A)) x--
        if (input.keyDown(Key.D)) x++

        if (y < 0) y = 0
        if (y >= COUNT) y = COUNT - 1
        if (x < 0) x = 0
        if (x >= COUNT) x = COUNT - 1

        if(input.keyDown(Key.SPACE)) placeOrb()
    }

    private fun placeOrb() {
        val i = x+y*COUNT

        val orb = grid[i]


    }

    override fun render(view: View<*>, renderer: Renderer) {
        renderer.color = Color.gray
        renderer.fillRect(view.bounds)

        renderer.color = Color.white

        for (y in 0..<COUNT) {
            for (x in 0..<COUNT) {
                val orb = grid[x + y * COUNT]

                if (orb.count == 0) continue

                val rx = x * SIZE + 2
                val ry = y * SIZE + 2
                val rw = SIZE - 4
                val rh = SIZE - 4

                val box = Box(rx.toDouble(), ry.toDouble(), rw.toDouble(), rh.toDouble())

                renderer.color = Color.white
                renderer.fillRect(box)

                renderer.color = orb.kind.color
                renderer.drawString(orb.count.toString(), box)
            }
        }
    }

    override fun halt(view: View<*>) {
    }
}