<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Bus Form</title>

    <!-- External CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">
	<%-- ===== SUCCESS / ERROR MESSAGES ===== --%>
		    <c:if test="${not empty successMsg}">
		        <div class="msg success">${successMsg}</div>
		    </c:if>

		    <c:if test="${not empty errorMsg}">
		        <div class="msg error">${errorMsg}</div>
		    </c:if>
    <%-- =================================== --%>
	 <h2>
        <c:choose>
            <c:when test="${bus.id != null}">
                Update Bus
            </c:when>
            <c:otherwise>
                Add New Bus
            </c:otherwise>
        </c:choose>
    </h2>

    <!-- Decide action dynamically -->
    <form 
        action="${pageContext.request.contextPath}/bus/${bus.id == null ? 'save' : 'update/' += bus.id}"
        method="post">

        <!-- Hidden ID for update -->
        <c:if test="${bus.id != null}">
            <input type="hidden" name="id" value="${bus.id}">
        </c:if>

        <label>Bus Name</label>
        <input type="text" name="name" value="${bus.name}" required>

        <label>Source</label>
        <input type="text" name="source" value="${bus.source}" required>

        <label>Destination</label>
        <input type="text" name="destination" value="${bus.destination}" required>

        <label>Total Seats</label>
        <input type="number" name="seats" value="${bus.seats}" required min="1">

        <label>Fare</label>
        <input type="number" name="fare" value="${bus.fare}" required step="0.01">

        <button type="submit">
            <c:choose>
                <c:when test="${bus.id != null}">
                    Update Bus
                </c:when>
                <c:otherwise>
                    Save Bus
                </c:otherwise>
            </c:choose>
        </button>

        <a href="${pageContext.request.contextPath}/bus/list" class="back-btn">
            Back to List
        </a>

    </form>
</div>

</body>
</html>
