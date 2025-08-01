<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <meta charset="UTF-8">
    <title>DashBoard</title>
</head>
<body>
<form method="post" action="AddBid">

  <div class="mb-3">
    <label for="productid" class="form-label">Product ID</label>
    <input type="text" class="form-control" id="productID" name="productID">
  </div>

  <div class="mb-3">
    <label for="BiddingAmount" class="form-label">Bidding Amount</label>
    <input type="number" class="form-control" id="BiddingAmount" name="BiddingAmount">
  </div>

  <div class="mb-3">
    <label for="phone">Phone Number:</label>
    <input type="tel" class="form-control" id="phone" name="phone" placeholder="123-456-7890" required>
  </div>
  
  <div class="mb-3 form-check">
    <input type="checkbox" class="form-check-input" id="exampleCheck1">
    <label class="form-check-label" for="exampleCheck1">Confirm</label>
  </div>
  
  <input type="submit" value="register">

</form>
<form action="TotalBidServ" method = "post">
<button type ="submit">Total Bids</button>

</form>
</body>
</html>
