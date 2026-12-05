<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Profile</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css?v=3">
</head>
<body>
    <div class="profile-card">
        <div class="profile-header">
            <div class="avatar"><c:out value="${profile.name.substring(0,1).toUpperCase()}"/></div>
            <h1><c:out value="${profile.name}"/></h1>
            <span class="id-badge"><c:out value="${profile.studentID}"/></span>
        </div>

        <div class="detail">
            <div class="detail-label">Programme</div>
            <div class="detail-value"><c:out value="${profile.programme}"/></div>
        </div>
        <div class="detail">
            <div class="detail-label">Email</div>
            <div class="detail-value"><c:out value="${profile.email}"/></div>
        </div>
        <div class="detail">
            <div class="detail-label">Hobbies</div>
            <div class="detail-value"><c:out value="${profile.hobbies}"/></div>
        </div>

        <div class="intro-box">
            <div class="detail-label">Self-Introduction</div>
            <div class="detail-value"><c:out value="${profile.introduction}"/></div>
        </div>
        <a class="edit-btn" href="${pageContext.request.contextPath}/ViewProfilesServlet">View All Profiles</a>
        <a class="edit-btn" href="${pageContext.request.contextPath}/index.html">Submit Another</a>
    </div>
</body>
</html>