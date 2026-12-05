package controller;

import dao.ProfileDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ProfileBean;

@WebServlet(name = "ViewProfilesServlet", urlPatterns = {"/ViewProfilesServlet"})
public class ViewProfilesServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String keyword = request.getParameter("q");

        try {
            List<ProfileBean> profiles;
            if (keyword != null && !keyword.trim().isEmpty()) {
                profiles = dao.searchProfiles(keyword.trim());
                request.setAttribute("keyword", keyword.trim());
            } else {
                profiles = dao.getAllProfiles();
            }
            request.setAttribute("profiles", profiles);
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("message", "Could not load profiles: " + e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}