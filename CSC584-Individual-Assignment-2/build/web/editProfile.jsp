<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Profile</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css?v=3">
</head>
<body>
    <div class="container">
        <h1>Edit Profile</h1>
        <p class="subtitle">Update the details below.</p>

        <form action="EditProfileServlet" method="post">
            <div class="field">
                <label for="studentID">Student ID</label>
                <input type="text" id="studentID" name="studentID"
                       value="<c:out value='${profile.studentID}'/>" readonly>
            </div>
            <div class="field">
                <label for="name">Full Name</label>
                <input type="text" id="name" name="name"
                       value="<c:out value='${profile.name}'/>" required>
            </div>
            <div class="field">
                <label for="programme">Programme</label>
                <input type="text" id="programme" name="programme"
                       value="<c:out value='${profile.programme}'/>" required>
            </div>
            <div class="field">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email"
                       value="<c:out value='${profile.email}'/>" required>
            </div>
            <div class="field">
                <label for="hobbies">Hobbies</label>
                <input type="text" id="hobbies" name="hobbies"
                       value="<c:out value='${profile.hobbies}'/>">
            </div>
            <div class="field">
                <label for="introduction">Short Self-Introduction</label>
                <textarea id="introduction" name="introduction" rows="5"><c:out value="${profile.introduction}"/></textarea>
            </div>
            <button type="submit">Save Changes</button>
        </form>

        <a class="cancel-link" href="${pageContext.request.contextPath}/ViewProfilesServlet">Cancel</a>
    </div>
</body>
</html>