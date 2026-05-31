
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Admin Panel</title>

<%@include file="Components/common_css_js.jsp"%>

<style>

body{
	background:#f4f6f9;
}

.main-card{
	border:none;
	border-radius:20px;
	box-shadow:0px 8px 25px rgba(0,0,0,0.15);
	overflow:hidden;
}

.left-panel{
	background:linear-gradient(135deg,#141e30,#243b55);
	color:white;
	padding:50px;
	height:100%;
}

.left-panel h2{
	font-weight:bold;
}

.right-panel{
	padding:40px;
	background:white;
}

.form-control{
	height:45px;
	border-radius:10px;
}

textarea.form-control{
	height:90px;
}

.btn-custom{
	background:#141e30;
	color:white;
	border-radius:10px;
	width:100%;
	padding:10px;
	font-weight:bold;
}

.btn-custom:hover{
	background:#243b55;
	color:white;
}

.nav-tabs .nav-link{
	font-weight:bold;
	color:black !important;
}

.nav-tabs .nav-link.active{
	background:#141e30 !important;
	color:white !important;
	border:none;
}

</style>

</head>

<body>


	<%@include file="Components/admin-navbar.jsp"%>

	<div class="container mt-5">

		<div class="row justify-content-center">

			<div class="col-md-10">

				<div class="card main-card">

					<div class="row g-0">

						<div class="col-md-5 left-panel text-center">

							<img src="Images/admin.png"
								style="max-width:120px;"
								class="img-fluid mb-4">

							<h2>Admin Dashboard</h2>

							<p class="mt-4">

								Manage Products, Orders, Users,
								Sellers and Categories from
								the admin panel.

							</p>

						</div>

						<div class="col-md-7 right-panel">

							<ul class="nav nav-tabs mb-4">

								<li class="nav-item">

									<button class="nav-link active"
										data-bs-toggle="tab"
										data-bs-target="#login">

										Admin Login

									</button>

								</li>

								<li class="nav-item">

									<button class="nav-link"
										data-bs-toggle="tab"
										data-bs-target="#register">

										Admin Register

									</button>

								</li>

							</ul>

							<div class="tab-content">

								<div class="tab-pane fade show active"
									id="login">

									<h3 class="text-center mb-4">

										Admin Login

									</h3>

									<form action="LoginServlet"
										method="post">

										<input type="hidden"
											name="login"
											value="admin">

										<div class="mb-3">

											<label>Email</label>

											<input type="email"
												name="email"
												class="form-control"
												required>

										</div>

										<div class="mb-3">

											<label>Password</label>

											<input type="password"
												name="password"
												class="form-control"
												required>

										</div>

										<button type="submit"
											class="btn btn-custom">

											Login

										</button>

									</form>

								</div>

								<div class="tab-pane fade"
									id="register">

									<h3 class="text-center mb-4">

										Admin Registration

									</h3>

									<%
									String msg = (String) session.getAttribute("msg");

									if(msg != null){
									%>

									<div class="alert alert-success text-center">

										<%=msg%>

									</div>

									<%
									session.removeAttribute("msg");
									}
									%>

									<form action="AdminRegisterServlet"
										method="post">

										<div class="mb-3">

											<label>Name</label>

											<input type="text"
												name="name"
												class="form-control"
												required>

										</div>

										<div class="mb-3">

											<label>Email</label>

											<input type="email"
												name="email"
												class="form-control"
												required>

										</div>

										<div class="mb-3">

											<label>Phone</label>

											<input type="text"
												name="phone"
												class="form-control"
												pattern="[0-9]{10}"
												maxlength="10"
												minlength="10"
												title="Mobile number must be exactly 10 digits"
												required>

										</div>

										<div class="mb-3">

											<label>Password</label>

											<input type="password"
												name="password"
												class="form-control"
												pattern="^(?=.*[A-Z])(?=.*[!@#$%^&*()_+])[A-Za-z\\d!@#$%^&*()_+]{8,}$"
												title="Password must contain minimum 8 characters, one uppercase letter and one special character"
												required>

										</div>

										<div class="mb-3">

											<label>Gender</label>

											<select name="gender" class="form-control" required>
												<option value="">Select Gender</option>
												<option value="Male">Male</option>
												<option value="Female">Female</option>
												<option value="Other">Other</option>
											</select>

										</div>

										<div class="mb-3">

											<label>Address</label>

											<textarea name="address"
												class="form-control"
												required></textarea>

										</div>

										<button type="submit"
											class="btn btn-custom">

											Register

										</button>

									</form>

								</div>

							</div>

						</div>

					</div>

				</div>

			</div>

		</div>

	</div>

</body>
</html>

