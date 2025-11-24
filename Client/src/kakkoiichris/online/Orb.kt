package kakkoiichris.online

import java.awt.Color

data class Orb(val kind: Kind = Kind.NONE, val count: Int = 0) {
    enum class Kind(r: Int, g: Int, b: Int) {
        NONE(0, 0, 0),
        RED(255, 0, 0),
        YELLOW(255, 255, 0),
        GREEN(0, 255, 0),
        BLUE(0, 0, 255);

        val color = Color(r, g, b)
    }
}