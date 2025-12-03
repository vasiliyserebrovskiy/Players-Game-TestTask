package com.sitool;

import com.sitool.server.MessageRouterServer;

/**
 * Class ServerApp
 * Entry point for the message router server application.
 */
public class ServerApp {
    public static void main(String[] args) throws Exception {
        new MessageRouterServer(2).start(9000);
    }
}
