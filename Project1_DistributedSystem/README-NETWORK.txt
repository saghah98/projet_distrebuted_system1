========================================
DISTRIBUTED CALCULATION SYSTEM
Network Setup Guide
========================================

QUICK START
-----------
1. Double-click launcher.bat for an interactive menu
2. Or use individual batch files:
   - start-server.bat [port]
   - start-java-client.bat [host] [port]
   - start-c-client.bat [host] [port]

CONNECTING FROM OTHER PCs
--------------------------
The server now binds to all network interfaces and accepts connections from any IP address.

STEP 1: Find Your Server's IP Address
   On the server PC, open Command Prompt and run:
   > ipconfig
   
   Look for "IPv4 Address" under your active network adapter.
   Example: 192.168.1.100

STEP 2: Configure Firewall
   Windows Firewall may block incoming connections. To allow:
   - Open Windows Defender Firewall
   - Click "Advanced settings"
   - Click "Inbound Rules" > "New Rule"
   - Select "Port" > Next
   - Select "TCP" and enter port 5000 (or your custom port)
   - Allow the connection > Next
   - Apply to all profiles > Next
   - Name it "Calculation Server" > Finish

STEP 3: Start the Server
   On the server PC:
   > start-server.bat
   or
   > start-server.bat 5000

STEP 4: Connect from Client PC
   On any client PC (must be on same network):
   > start-java-client.bat 192.168.1.100
   or
   > start-c-client.bat 192.168.1.100 5000

BATCH FILE OPTIONS
------------------

launcher.bat
   Interactive menu with all options:
   - Start server (default or custom port)
   - Start clients (local or remote)
   - Compile all components
   - View server logs

start-server.bat [port]
   Examples:
   > start-server.bat          (uses port 5000)
   > start-server.bat 8080     (uses port 8080)

start-java-client.bat [host] [port]
   Examples:
   > start-java-client.bat                    (connects to 127.0.0.1:5000)
   > start-java-client.bat 192.168.1.100      (connects to 192.168.1.100:5000)
   > start-java-client.bat 192.168.1.100 8080 (connects to 192.168.1.100:8080)

start-c-client.bat [host] [port]
   Examples:
   > start-c-client.bat                    (connects to 127.0.0.1:5000)
   > start-c-client.bat 192.168.1.100      (connects to 192.168.1.100:5000)
   > start-c-client.bat 192.168.1.100 8080 (connects to 192.168.1.100:8080)

TESTING LOCALLY
---------------
1. Start server: start-server.bat
2. Start client: start-java-client.bat
   (or start-c-client.bat)
3. Enter calculations and test

TESTING ON NETWORK
------------------
Server PC:
1. Find IP: ipconfig
2. Configure firewall (see STEP 2 above)
3. Start server: start-server.bat

Client PC (same network):
1. Start client: start-java-client.bat <server-ip>
2. Test calculations

TROUBLESHOOTING
---------------
Problem: "Connection refused"
Solution: 
   - Verify server is running
   - Check firewall settings
   - Verify IP address and port
   - Ensure both PCs are on same network

Problem: "No route to host"
Solution:
   - Ping the server IP: ping 192.168.1.100
   - Check network connection
   - Verify server IP address

Problem: Client can't compile
Solution:
   - Java client: Ensure JDK is installed
   - C client: Ensure GCC/MinGW is installed

Problem: Server shows "Address already in use"
Solution:
   - Another program is using the port
   - Change port: start-server.bat 8080
   - Or close the other program

PORT REQUIREMENTS
-----------------
Default: 5000 (can be changed)
Protocol: TCP
Firewall: Must allow incoming TCP connections

NETWORK REQUIREMENTS
--------------------
- Server and clients must be on same network (or have routing between networks)
- Firewall must allow connections on the specified port
- Server PC must have a static or known IP address

LOGS
----
Server logs all connections and calculations to:
   server/logs.txt

View logs using launcher.bat option 8, or:
   > type server\logs.txt

========================================
