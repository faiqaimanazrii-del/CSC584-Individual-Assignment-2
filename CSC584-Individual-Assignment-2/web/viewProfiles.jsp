<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>All Profiles</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css?v=3">
</head>
<body>
    <div class="list-card">
        <h1>All Profiles</h1>
        <p class="subtitle">Search, edit or delete saved profiles.</p>

        <form class="search-bar" action="ViewProfilesServlet" method="get">
            <input type="text" name="q" value="<c:out value='${keyword}'/>"
                   placeholder="Search by name or Student ID">
            <button type="submit">Search</button>
        </form>

        <c:if test="${not empty keyword}">
            <p class="result-note">
                Showing results for "<c:out value="${keyword}"/>".
                <a href="ViewProfilesServlet">Clear search</a>
            </p>
        </c:if>

        <div class="table-wrap">
            <table class="profile-table">
                <thead>
                    <tr>
                        <th>Student ID</th>
                        <th>Name</th>
                        <th>Programme</th>
                        <th>Email</th>
                        <th>Hobbies</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${profiles}">
                        <tr>
                            <td><c:out value="${p.studentID}"/></td>
                            <td><c:out value="${p.name}"/></td>
                            <td><c:out value="${p.programme}"/></td>
                            <td><c:out value="${p.email}"/></td>
                            <td><c:out value="${p.hobbies}"/></td>
                            <td class="action-cell">
                                <a class="edit-link"
                                   href="EditProfileServlet?studentID=<c:out value='${p.studentID}'/>">Edit</a>
                                <form action="DeleteProfileServlet" method="post"
                                      onsubmit="return confirm('Delete this profile?');">
                                    <input type="hidden" name="studentID" value="<c:out value='${p.studentID}'/>">
                                    <button type="submit" class="delete-btn">Delete</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty profiles}">
                        <tr>
                            <td colspan="6" class="empty-row">No profiles found.</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>

        <a class="edit-btn" href="${pageContext.request.contextPath}/index.html">+ Add New Profile</a>
    </div>
</body>
</html>