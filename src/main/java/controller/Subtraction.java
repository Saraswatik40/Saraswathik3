package controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/x")
public class Subtraction extends HttpServlet{
protected void doPost(HttpServletRequest arg0, HttpServletResponse arg1) throws IOException {
	String a=arg0.getParameter("v1");
	String b=arg0.getParameter("v2");
	int ca=Integer.parseInt(a);
	int cb=Integer.parseInt(b);
	arg1.getWriter().print(ca+cb);
}
}
