<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Bus List</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">

    <h2>Available Buses</h2>

    <div style="text-align:right; margin-bottom:15px;">
        <a href="${pageContext.request.contextPath}/bus/add" class="back-btn">
            + Add New Bus
        </a>
    </div>

    <table width="100%" border="1" cellpadding="10" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th>
                <th>Bus Name</th>
                <th>Source</th>
                <th>Destination</th>
                <th>Seats</th>
                <th>Fare</th>
                <th>Actions</th>
            </tr>
        </thead>

        <tbody>
            <c:choose>
                <c:when test="${empty buses}">
                    <tr>
                        <td colspan="7" style="text-align:center;">
                            No buses available
                        </td>
                    </tr>
                </c:when>

                <c:otherwise>
                    <c:forEach var="bus" items="${buses}">
                        <tr>
                            <td>${bus.id}</td>
                            <td>${bus.name}</td>
                            <td>${bus.source}</td>
                            <td>${bus.destination}</td>
                            <td>${bus.seats}</td>
                            <td>${bus.fare}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/bus/edit/${bus.id}">
                                    Edit
                                </a>
                                |
                                <a href="${pageContext.request.contextPath}/bus/delete/${bus.id}"
                                   onclick="return confirm('Are you sure you want to delete this bus?');">
                                    Delete
                                </a>
								
								
								                   <!-- Add your seat layout link here -->
								                   <a href="${pageContext.request.contextPath}/bus/seat-layout/${bus.id}" class="btn btn-primary">
								                       View Seats
								                   </a>
								              
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>

</div>

</body>
</html>
