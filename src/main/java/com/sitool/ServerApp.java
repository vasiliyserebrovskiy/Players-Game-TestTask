package com.sitool;

import com.sitool.server.MessageRouterServer;

/**
 * ServerApp class.
 * Entry point for the message router server application.
 * <p>
 * It starts a MessageRouterServer instance with 2 threads
 * and listens for incoming player connections on port 9000.
 */
public class ServerApp {
    public static void main(String[] args) throws Exception {
        new MessageRouterServer(2).start(9000);
    }
}
