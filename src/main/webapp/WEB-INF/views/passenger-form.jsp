<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
    <title>Passenger Details</title>
    <style>
        .form-group { margin-bottom: 15px; }
        label { display: block; font-weight: bold; }
    </style>
</head>
<body>
    <h2>Booking for Bus: ${booking.bus.name}</h2>
    <h3>Seat Number: ${booking.seatNo}</h3>

    <form action="${pageContext.request.contextPath}/save" method="POST">
        <input type="hidden" name="bus.id" value="${booking.bus.id}" />
        <input type="hidden" name="seatNo" value="${booking.seatNo}" />

        <div class="form-group">
            <label>Passenger Name:</label>
            <input type="text" name="passengerName" required />
        </div>

        <div class="form-group">
            <label>Phone Number:</label>
            <input type="text" name="phone" required />
        </div>

        <button type="submit">Complete Booking</button>
    </form>
</body>
</html>