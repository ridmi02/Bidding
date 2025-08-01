<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="css/bootstrap.min.css">
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="checkbidServ" method="post">

  <div class="mb-3">
    <label for="productID" class="form-label">Product ID</label>
    <input type="text" class="form-control" id="productID" name="productID">
  </div>

  

  <div class="mb-3">
    <label for="phone">Phone Number:</label>
    <input type="tel" class="form-control" id="phone" name="phone" placeholder="123-456-7890" required>
  </div>
  
  
  
 <button type="submit" class="btn btn-primary">Check</button>

</form>
</body>
</html>