package com.sitool;

import com.sitool.server.MessageRouterServer;

public class ServerApp {
    public static void main(String[] args) throws Exception {
        new MessageRouterServer().start(9000);
    }
}
