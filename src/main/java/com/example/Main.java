package com.example;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;


public class Main {

    public static void main(String[] args) throws Exception {

        // Create Jetty server on port 8080
        Server server = new Server(8080);

        // Create servlet context
        ServletContextHandler context = new ServletContextHandler();
        context.setContextPath("/");
        context.addServlet(RootServlet.class, "/");
        context.addServlet(HelloServlet.class, "/hello");
        context.addServlet(HelloServlet.class, "/hello/*");




        // Attach context to server
        server.setHandler(context);

        // Start server
        server.start();
        server.join();
    }
}



