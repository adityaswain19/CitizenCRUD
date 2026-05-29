<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ICitizen</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css"
	integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm"
	crossorigin="anonymous" />
</head>
<body>
	<div class="container mt-5">
		<div class="card">
			<div class="card-header h2 text-primary bg-secondary">Citizen
				Enrollment Form</div>
			<div class="card-body">
				<div class="container">
					<form id="citizenForm" action="./save-citizen" method="post"
						enctype="multipart/form-data" novalidate>


						<div class="row">

							<div class="col-6 mb-3">
								<label for="nameId" class="font-weight-bold">Name</label> <input
									type="text" name="nameId" id="nameId" class="form-control">
								<div class="invalid-feedback">Please enter the name.</div>
							</div>

							<div class="col-6 mb-3">
								<label for="emailId" class="font-weight-bold">Email</label> <input
									type="text" name="emailId" id="emailId" class="form-control">
								<div class="invalid-feedback">Please enter a valid email.</div>
							</div>
							<div class="col-3 mb-3">
								<label for="countryId" class="font-weight-bold">Country</label>
								<select id="countryId" name="countryId" class='form-control'>
									<option>-select-</option>
									<c:forEach items="${countries}" var="co">
										<option value="${co.id}">${co.name}</option>
									</c:forEach>
								</select>
								<div class="invalid-feedback">Please select a country</div>
							</div>
							<div class="col-3 mb-3">
								<label for="stateId" class="font-weight-bold">State</label> <select
									id="stateId" name="stateId" class='form-control'>
									<option>-select-</option>

								</select>
								<div class="invalid-feedback">Please select a state</div>
							</div>


							<div class="col-4 mb-3">
								<label for="proofId" class="font-weight-bold">Upload Id
									proof</label> <input type="file" name="proofId" id="proofId"
									class="form-control">
								<div class="invalid-feedback">Please enter a id proof</div>
							</div>


						</div>

						<div class="text-center mt-3">
							<input type="submit" class="btn btn-success" value='save'>
							<input type="reset" class="btn btn-warning" value="Reset">
						</div>
					</form>
				</div>
			</div>
		</div>
		
 <div class="container">
        <div class="h2 text-primary mt-3">Order Details</div>

        <table class="table table-bordered table-striped mt-3">
            <thead>
                <tr>
                    <th>Sl.#</th>
                    <th>Order ID</th>
                    <th>Quantity</th>
                    <th>Order Date</th>
                    <th>Customer</th>
                    <th>Product</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach items="${ordersList}" var="order" varStatus="counter">
                    <tr>
                        <td>${counter.count}</td>
                        <td>${order.id}</td>
                        <td>${order.quantity}</td>
                        <td><fmt:formatDate value="${order.orderDate}" pattern="dd/MM/yyyy"/></td>
                        <td>${order.customers.name}</td>
                        <td>${order.products.name}</td>

                        <td>
                            <!-- FIXED: Correct ID Used -->
                            <a href="./delete?orderId=${order.id}" class="btn btn-danger">Delete</a>
                            <a href="./update?orderId=${order.id}" class="btn btn-warning">Update</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>

        </table>
    </div>

		
<script src="https://code.jquery.com/jquery-2.2.4.js" integrity="sha256-iT6Q9iMJYuQiMWNd9lDyBUStIq/8PuOW33aOqmvFpqI=" crossorigin="anonymous"></script>
<script type="text/javascript">

	$("#countryId").change(function(e){
		
		$.ajax({
			  url: "http://localhost:8098/citizenCRUD/state-by-contry-id",
			  type: "GET",
			  data: {
			      cId: $(this).val()		     
			  },
			  success: function(response) {
			      var state=$("#stateId");
			      $(state).find("option").remove();
			      $(state).append("<option value='0'>-select-</option>")
				  $(response).each(function(i,e){
			    	  $(state).append("<option value="+e.id+">"+e.name+"</option>");
			      });
			  },
			  error: function(xhr, status, error) {
			      console.error("Error submitting data: ", error);
			  }
			});
		
		
		
		
		
		
	});


</script>


</body>
</html>