TEXT ADVENTURE GAME - JAVA FRONTEND + BACKEND
==============================================

Requirements
------------
- Windows, macOS, or Linux
- JDK 17 or newer
- VS Code, IntelliJ IDEA, Eclipse, or any Java editor

Project structure
-----------------
AdventureGame/
    backend/
        GameServer.java
        ClientHandler.java
        Game.java
        Player.java
        Room.java
        Monster.java

    frontend/
        GameClient.java

How to run on Windows
---------------------

1. Install JDK 17 or newer.

2. Open Command Prompt.

3. Go to the backend directory. Example:

   cd Desktop\AdventureGame\backend

4. Compile:

   javac *.java

5. Start the server:

   java GameServer

   Keep this window open.

6. Open a SECOND Command Prompt.

7. Go to the frontend directory:

   cd Desktop\AdventureGame\frontend

8. Compile:

   javac GameClient.java

9. Start the frontend:

   java GameClient

10. The game window will open.

How to play
------------
The game starts in the Village.

Goal:
- Go north to the Dark Forest.
- Go east to the Goblin Cave.
- Defeat the Goblin using ATTACK.
- Go east to the Treasure Room.
- Collect the Golden Crown.
- You win!

Commands:
---------
N / NORTH       Move north
S / SOUTH       Move south
E / EAST        Move east
W / WEST        Move west
LOOK / L        Look around
ATTACK / A      Attack a monster
INVENTORY / I   Show inventory
STATUS          Show player status
HELP / ?        Show commands
QUIT            Exit game

Important
---------
Start GameServer BEFORE starting GameClient.

The frontend connects to:
localhost:5000

For another computer on the same network:
- Start the server on the server computer.
- Find its local IP address.
- Change SERVER_HOST in GameClient.java from "localhost"
  to the server computer's IP address.
- Make sure Windows Firewall allows TCP port 5000.
