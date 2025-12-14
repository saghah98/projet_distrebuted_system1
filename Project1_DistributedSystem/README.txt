Structure:
  server/        - Java server (Server.java, ClientHandler.java, Logger.java, logs.txt)
  client-java/   - Java client (Client.java)
  client-c/      - C client (client.c, Makefile)
  docs/          - architecture and sequence diagrams + report
How to compile & run:
  Java server:
    cd server
    javac Server.java ClientHandler.java Logger.java
    java Server
  Java client (in another terminal):
    cd client-java
    javac Client.java
    java Client
  C client (Linux/Mac or MinGW on Windows):
    cd client-c
    make
    ./client   (or client.exe on Windows)
Notes:
  - Server listens on port 5000 by default. Change in source if needed.
  - Protocol: 3 lines, exact format (NUMBER : <value>) etc.
  - Logs are appended to server/logs.txt.