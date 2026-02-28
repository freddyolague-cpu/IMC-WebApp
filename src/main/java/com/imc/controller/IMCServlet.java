package com.imc.controller;

import com.imc.model.IMCRegistro;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/calcularIMC")
public class IMCServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            double peso = Double.parseDouble(request.getParameter("peso"));
            double estatura = Double.parseDouble(request.getParameter("estatura"));

            IMCRegistro registro = new IMCRegistro();

            double resultado = registro.calcularIMC(peso, estatura);

            request.setAttribute("resultado", resultado);

            request.getRequestDispatcher("calcular.jsp").forward(request, response);

        } catch (Exception e) {

            request.setAttribute("error", "Datos inválidos");

            request.getRequestDispatcher("calcular.jsp").forward(request, response);

        }
    }
}