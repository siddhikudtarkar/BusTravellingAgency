<html>
<head>
    <title>Payment</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bus.css">
</head>
<body>

<div class="container">
    <h2>Payment</h2>

    <p>Total Amount: ₹${amount}</p>

    <!-- PAYPAL BUTTON (SANDBOX) -->
    <form action="https://www.sandbox.paypal.com/cgi-bin/webscr" method="post">
        <input type="hidden" name="cmd" value="_xclick">
        <input type="hidden" name="business" value="sb-business@paypal.com">
        <input type="hidden" name="item_name" value="Bus Booking">
        <input type="hidden" name="amount" value="${amount}">
        <input type="hidden" name="currency_code" value="INR">

        <input type="hidden" name="return"
               value="${pageContext.request.contextPath}/payment/success?bookingId=${bookingId}">
        <input type="hidden" name="cancel_return"
               value="${pageContext.request.contextPath}/payment/cancel">

        <button type="submit">Pay with PayPal</button>
    </form>
</div>

</body>
</html>
