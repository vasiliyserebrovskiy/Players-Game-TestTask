# Player Application

A simple message-based communication system demonstrating two ways of running players:
In-memory mode — both players run inside a single Java process using an in-memory transfer mechanism.
Socket mode — players run in separate Java processes and communicate through a socket-based message router server.

## Project structure

- src/ – Java source code
- scripts/ – scripts for building and running the application

### Scripts
    - run_App.bat – builds and runs both players in one Java process using InMemoryTransfer.
    - run_Server.bat – builds and runs three separate Java processes:
         1. ServerApp – message router server
         2. Player2App – runs player 2
         3. Player1App – runs player 1 (initiator)