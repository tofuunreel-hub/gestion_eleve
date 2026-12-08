package com.s4m.jee.control;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class BonjourServlet
 */
@WebServlet("/BonjourServlet")
public class BonjourServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public BonjourServlet() {
		super();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// récupération des paramètres
		String mail = request.getParameter("email");
		String choixMedia = request.getParameter("media");
		System.out.println("Choix Media : " + choixMedia);
		String[] choixOrdi = request.getParameterValues("ordi");

		PrintWriter out = response.getWriter();
		out.println("<html>");
		out.println("<head><title>Ma première page avec servlet</title></head>");
		out.println("<body>");
		out.println("<h1>Ma première page avec servlet</h1>");
		if (mail != null && !mail.equals("")) {
			out.println("La valeur du paramètre email est : " + mail);
		}
		if (choixOrdi != null) {
			out.println("<UL>");
			for (int i = 0; i < choixOrdi.length; i++) {
				out.println("<LI>" + choixOrdi[i] + "</LI>");
			}
			out.println("</UL>");
		}
		// Récupération de la valeur du paramètre media
		if (choixMedia != null && !choixMedia.equals("")) {
			out.println("<UL>");
			out.println("<LI>" + choixMedia + "</LI>");
			out.println("</UL>");
		}
		out.println("<h2 align=‘center’><font color = ‘red’>Hello World !!!!!!</font></h2>");
		out.println("</body>");
		out.println("</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
