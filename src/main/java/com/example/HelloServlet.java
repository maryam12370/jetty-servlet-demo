package com.example;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {


        String path = req.getPathInfo();

        String name = (path != null && path.length() > 1)
                ? path.substring(1)
                : "guest";

        resp.getWriter().println("Hello " + name);
    }
}

