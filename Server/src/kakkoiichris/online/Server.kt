package kakkoiichris.online

import java.net.ServerSocket

class Server: Runnable {
    private val socket = ServerSocket(PORT)

    private val clients = mutableListOf<ClientHandler>()

    override fun run() {
        while (true) {
            val socket = socket.accept()

            println("New client connected @ ${socket.inetAddress}")

            val client = ClientHandler(this, socket)

            clients.add(client)

            client.start()
        }
    }


    companion object{
        const val PORT = 9694
    }
}