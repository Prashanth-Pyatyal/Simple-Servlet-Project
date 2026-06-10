package servlet_calci;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/c")
public class calci extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int a = Integer.parseInt(req.getParameter("num1"));
        int b = Integer.parseInt(req.getParameter("num2"));

        String op = req.getParameter("operator");

        switch (op) {

        case "+":
            resp.getWriter().print("Addition: " + (a + b));
            break;

        case "-":
            resp.getWriter().print("Subtraction: " + (a - b));
            break;

        case "*":
            resp.getWriter().print("Multiplication: " + (a * b));
            break;

        case "/":
            if (b != 0)
                resp.getWriter().print("Division: " + (a / b));
            else
                resp.getWriter().print("Cannot divide by zero");
            break;

        default:
            resp.getWriter().print("Invalid Operator");
        }
    }
}