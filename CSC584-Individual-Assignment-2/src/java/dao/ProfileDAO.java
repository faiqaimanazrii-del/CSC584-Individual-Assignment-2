package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.ProfileBean;

public class ProfileDAO {

    private static final String URL =
            "jdbc:mysql://localhost:3306/StudentProfilesDB?useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL driver not found", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Save a new profile
    public void insertProfile(ProfileBean p) throws SQLException {
        String sql = "INSERT INTO Profile "
                + "(studentID, name, programme, email, hobbies, introduction) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getStudentID());
            ps.setString(2, p.getName());
            ps.setString(3, p.getProgramme());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntroduction());
            ps.executeUpdate();
        }
    }

    // Get one profile by student ID (returns null if not found)
    public ProfileBean getProfileById(String studentID) throws SQLException {
        String sql = "SELECT * FROM Profile WHERE studentID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    // Get every profile
    public List<ProfileBean> getAllProfiles() throws SQLException {
        List<ProfileBean> list = new ArrayList<>();
        String sql = "SELECT * FROM Profile ORDER BY name";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    // Search by student ID or name (partial match)
    public List<ProfileBean> searchProfiles(String keyword) throws SQLException {
        List<ProfileBean> list = new ArrayList<>();
        String sql = "SELECT * FROM Profile WHERE studentID LIKE ? OR name LIKE ? ORDER BY name";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    // Delete one profile by student ID
    public void deleteProfile(String studentID) throws SQLException {
        String sql = "DELETE FROM Profile WHERE studentID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentID);
            ps.executeUpdate();
        }
    }

    // Update an existing profile (studentID identifies the row)
    public void updateProfile(ProfileBean p) throws SQLException {
        String sql = "UPDATE Profile SET name = ?, programme = ?, email = ?, "
                + "hobbies = ?, introduction = ? WHERE studentID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getProgramme());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getHobbies());
            ps.setString(5, p.getIntroduction());
            ps.setString(6, p.getStudentID());
            ps.executeUpdate();
        }
    }

    // Turn one database row into a ProfileBean
    private ProfileBean mapRow(ResultSet rs) throws SQLException {
        ProfileBean p = new ProfileBean();
        p.setStudentID(rs.getString("studentID"));
        p.setName(rs.getString("name"));
        p.setProgramme(rs.getString("programme"));
        p.setEmail(rs.getString("email"));
        p.setHobbies(rs.getString("hobbies"));
        p.setIntroduction(rs.getString("introduction"));
        return p;
    }
}