package controller;

import dao.ProfileDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ProfileBean;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // 1. Read the form values (names must match index.html)
        ProfileBean profile = new ProfileBean();
        profile.setStudentID(request.getParameter("studentId").trim());
        profile.setName(request.getParameter("name").trim());
        profile.setProgramme(request.getParameter("programme").trim());
        profile.setEmail(request.getParameter("email").trim());
        profile.setHobbies(request.getParameter("hobbies"));
        profile.setIntroduction(request.getParameter("intro"));

        // 2. Save to the database, then show the result
        try {
            dao.insertProfile(profile);
            request.setAttribute("profile", profile);
            forward(request, response, "profile.jsp");
        } catch (SQLIntegrityConstraintViolationException e) {
            request.setAttribute("message",
                    "A profile with Student ID " + profile.getStudentID() + " already exists.");
            forward(request, response, "error.jsp");
        } catch (SQLException e) {
            request.setAttribute("message",
                    "Could not save the profile: " + e.getMessage());
            forward(request, response, "error.jsp");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.html");
    }

    private void forward(HttpServletRequest request, HttpServletResponse response,
                         String page) throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher(page);
        dispatcher.forward(request, response);
    }
}