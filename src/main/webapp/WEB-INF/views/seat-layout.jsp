<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


<html>
<head>
    <title>Seat Layout</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">
    <h2>Select Seat</h2>

	<div class="seat-grid">
	    <c:forEach begin="1" end="${bus.seats}" var="seatNo">
			<c:choose>
			    <c:when test="${bookedSeats.contains(seatNo)}">
			        </c:when>
	            <c:otherwise>
	                <a href="${pageContext.request.contextPath}/booking/select/${bus.id}/${seatNo}"
	                   class="seat available" title="Click to book">${seatNo}</a>
	            </c:otherwise>
	        </c:choose>
	    </c:forEach>
	</div>

    <a href="${pageContext.request.contextPath}/bus/list" class="back-btn">
        Back to Bus List
    </a>
</div>

</body>
</html>

