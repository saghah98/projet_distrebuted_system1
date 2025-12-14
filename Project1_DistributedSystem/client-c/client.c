// client.c
// Simple TCP client that follows the protocol:
// NUMBER : <value>
// NUMBER : <value>
// OPERATOR : <op>

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#ifdef _WIN32
  #include <winsock2.h>
  #pragma comment(lib, "ws2_32.lib")
  typedef int socklen_t;
#else
  #include <sys/socket.h>
  #include <arpa/inet.h>
  #include <unistd.h>
#endif

#define DEFAULT_SERVER_IP "127.0.0.1"
#define DEFAULT_SERVER_PORT 5000
#define BUFSIZE 1024

int main(int argc, char *argv[]) {
#ifdef _WIN32
    WSADATA wsa;
    WSAStartup(MAKEWORD(2,2), &wsa);
#endif

    // Parse command line arguments
    const char *server_ip = DEFAULT_SERVER_IP;
    int server_port = DEFAULT_SERVER_PORT;
    
    if (argc > 1) {
        server_ip = argv[1];
    }
    if (argc > 2) {
        server_port = atoi(argv[2]);
        if (server_port <= 0) {
            server_port = DEFAULT_SERVER_PORT;
        }
    }
    
    printf("Connecting to server at %s:%d\n", server_ip, server_port);

    int sock;
    struct sockaddr_in server;
    char buf[BUFSIZE];

    sock = socket(AF_INET, SOCK_STREAM, 0);
    if (sock < 0) {
        perror("socket");
        return 1;
    }
    server.sin_family = AF_INET;
    server.sin_port = htons(server_port);
    server.sin_addr.s_addr = inet_addr(server_ip);

    if (connect(sock, (struct sockaddr*)&server, sizeof(server)) < 0) {
        perror("connect");
#ifdef _WIN32
        closesocket(sock);
        WSACleanup();
#else
        close(sock);
#endif
        return 1;
    }

    printf("Connected successfully!\n");
    printf("Type 'exit' or 'quit' to disconnect\n\n");

    char n1[100], n2[100], op[10];
    
    while (1) {
        printf("Enter number 1 (or 'exit' to quit): ");
        if (!fgets(n1, sizeof(n1), stdin)) break;
        
        // trim newline
        n1[strcspn(n1, "\r\n")] = 0;
        
        if (strcmp(n1, "exit") == 0 || strcmp(n1, "quit") == 0) {
            printf("Disconnecting...\n");
            break;
        }
        
        printf("Enter number 2: ");
        if (!fgets(n2, sizeof(n2), stdin)) break;
        n2[strcspn(n2, "\r\n")] = 0;
        
        if (strcmp(n2, "exit") == 0 || strcmp(n2, "quit") == 0) {
            printf("Disconnecting...\n");
            break;
        }
        
        printf("Enter operator (+ - * /): ");
        if (!fgets(op, sizeof(op), stdin)) break;
        op[strcspn(op, "\r\n")] = 0;
        
        if (strcmp(op, "exit") == 0 || strcmp(op, "quit") == 0) {
            printf("Disconnecting...\n");
            break;
        }

        char sendbuf[BUFSIZE];
        snprintf(sendbuf, sizeof(sendbuf), "NUMBER : %s\nNUMBER : %s\nOPERATOR : %s\n", n1, n2, op);

        if (send(sock, sendbuf, strlen(sendbuf), 0) < 0) {
            perror("send");
            break;
        }

        // receive response (one line)
        int len = recv(sock, buf, BUFSIZE-1, 0);
        if (len > 0) {
            buf[len] = 0;
            printf("Server response: %s\n\n", buf);
        } else {
            printf("No response or connection closed by server.\n");
            break;
        }
    }
    
    printf("Connection closed.\n");

#ifdef _WIN32
    closesocket(sock);
    WSACleanup();
#else
    close(sock);
#endif
    return 0;
}
