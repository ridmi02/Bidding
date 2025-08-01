<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Bids</title>
    <link rel="stylesheet" href="css/bootstrap.min.css"> <!-- Include Bootstrap CSS -->
</head>
<body>

<h1>All Bids</h1>

<c:set var="pro" value="${products}"/>

<!-- Check if the product object is not null before accessing its properties -->
<c:if test="${not empty pro}">
    <form action="submitBid" method="post"> <!-- Specify the form action -->
        <div class="mb-3">
            <label for="productID" class="form-label">Product ID</label>
            <input type="text" class="form-control" id="productID" name="productID" value="${pro.productid}" readonly>
        </div>

        <div class="mb-3">
            <label for="BiddingAmount" class="form-label">Bidding Amount</label>
            <input type="number" class="form-control" id="BiddingAmount" name="BiddingAmount" value="${pro.biddingAmount}" required readonly> <!-- Correct property name -->
        </div>

        <div class="mb-3">
            <label for="phone">Phone Number:</label>
            <input type="tel" class="form-control" id="phone" name="phone" value="${pro.phone}" placeholder="123-456-7890" required readonly>
        </div>

       
    </form>
</c:if>

<c:if test="${empty pro}">
    <div class="alert alert-danger">
        <strong>Error:</strong> No bid details available. Please check your input or try again later.
    </div>
</c:if>

<script src="js/bootstrap.bundle.min.js"></script> <!-- Include Bootstrap JS -->

<form action="update.jsp" method="post">
<input type="hidden" name="productID" value="${pro.productid}">
<input type="hidden" name="BiddingAmount" value="${pro.biddingAmount}">
<input type="hidden" name="phone" value="${pro.phone}">

<input type="submit" value ="Update">


</form>







</body>
</html>
