<%@page import="com.eazydeals.entities.Admin"%>
<%@page import="com.eazydeals.entities.Cart"%>
<%@page import="com.eazydeals.dao.CartDao"%>
<%@page import="com.eazydeals.entities.User"%>
<%@page import="com.eazydeals.entities.Seller"%>
<%@page import="java.util.List"%>
<%@page import="com.eazydeals.entities.Category"%>
<%@page import="com.eazydeals.helper.ConnectionProvider"%>
<%@page import="com.eazydeals.dao.CategoryDao"%>
<%
User user = (User) session.getAttribute("activeUser");
Admin admin = (Admin) session.getAttribute("activeAdmin");
Seller seller =(Seller) session.getAttribute("activeSeller");


CategoryDao catDao = new CategoryDao(ConnectionProvider.getConnection());
List<Category> categoryList = catDao.getAllCategories();
%>
<style>
/* ===============================
   CLASSIC & PREMIUM NAVBAR STYLE
   =============================== */

.navbar {
	font-weight: 500;
	padding: 12px 0;
	box-shadow: 0 4px 15px rgba(0, 0, 0, 0.25);
	background: linear-gradient(90deg, #1f1c2c, #928dab);
}

/* Brand */
.navbar-brand {
	font-size: 1.4rem;
	font-weight: 700;
	letter-spacing: 0.5px;
	color: #ffffff !important;
	transition: transform 0.3s ease;
}

.navbar-brand:hover {
	transform: scale(1.05);
}

/* Nav links */
.nav-link {
	color: #f1f1f1 !important;
	font-size: 0.95rem;
	margin: 0 6px;
	padding: 6px 12px;
	border-radius: 6px;
	transition: all 0.3s ease;
}

.nav-link:hover {
	background-color: rgba(255, 255, 255, 0.15);
	color: #ffffff !important;
}

/* Active look */
.nav-item .nav-link:active {
	transform: scale(0.97);
}

/* Dropdown */
.dropdown-menu {
	background-color: #ffffff !important;
	border-radius: 8px;
	border: none;
	padding: 8px 0;
	box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
	animation: dropdownFade 0.25s ease-in-out;
}

@keyframes dropdownFade {
	from {
		opacity: 0;
		transform: translateY(10px);
	}
	to {
		opacity: 1;
		transform: translateY(0);
	}
}

.dropdown-item {
	font-size: 0.9rem;
	padding: 8px 16px;
	color: #333333;
	transition: background-color 0.3s ease, color 0.3s ease;
}

.dropdown-item:hover {
	background-color: #1f1c2c !important;
	color: #ffffff !important;
}

/* Search bar */
form input.form-control {
	border-radius: 30px;
	border: none;
	padding: 8px 18px;
	box-shadow: inset 0 0 5px rgba(0, 0, 0, 0.2);
}

form input.form-control:focus {
	outline: none;
	box-shadow: 0 0 8px rgba(255, 255, 255, 0.6);
}

/* Search button */
form button.btn {
	border-radius: 30px;
	padding: 6px 18px;
	transition: all 0.3s ease;
}

form button.btn:hover {
	background-color: #ffffff;
	color: #1f1c2c;
}

/* Cart badge */
.badge {
	font-size: 0.65rem;
	padding: 5px 7px;
}

/* Navbar toggler */
.navbar-toggler {
	border: none;
}

.navbar-toggler:focus {
	box-shadow: none;
}

</style>
<nav class="navbar navbar-expand-lg custom-color" data-bs-theme="dark">

	<!-- admin nav bar  AAAAAAAAAAADMIN -->
	<%
	if (admin != null) {
	%>
	<div class="container">
		<a class="navbar-brand" href="admin.jsp"><i
			class="fa-sharp fa-solid fa-house" style="color: #ffffff;"></i>&ensp;EazyDeals</a>
		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarSupportedContent"
			aria-controls="navbarSupportedContent" aria-expanded="false"
			aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>
		<div class="collapse navbar-collapse" id="navbarSupportedContent">

			<div class="container text-end">
				<ul class="navbar-nav justify-content-end">
					<li class="nav-item"><button type="button"
							class="btn nav-link" data-bs-toggle="modal"
							data-bs-target="#add-category"><i class="fa-solid fa-plus fa-xs"></i>Add Category</button></li>
					<li class="nav-item"><button type="button"
							class="btn nav-link" data-bs-toggle="modal"
							data-bs-target="#add-product"><i class="fa-solid fa-plus fa-xs"></i>Add Product</button></li>
					<li class="nav-item">
                        <a class="nav-link" aria-current="page"
                           href="admin_profile.jsp">

                           <%=admin.getName()%>

                        </a>
                    </li>
					<li class="nav-item"><a class="nav-link" aria-current="page"
						href="LogoutServlet?user=admin"><i
							class="fa-solid fa-user-slash fa-sm" style="color: #fafafa;"></i>&nbsp;Logout</a></li>
				</ul>
			</div>
		</div>
	</div>
	<%
	} else if (seller != null) {

   	%>

	<!-- AAAAAAAAAADMIN end -->
	<!-- admin nav bar  Sellerrrrrrrrrrrr BAR -->

    	<div class="container">
    		<a class="navbar-brand" href="seller-dashboard.jsp"><i
    			class="fa-sharp fa-solid fa-house" style="color: #ffffff;"></i>&ensp;EazyDeals</a>
    		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
    			data-bs-target="#navbarSupportedContent"
    			aria-controls="navbarSupportedContent" aria-expanded="false"
    			aria-label="Toggle navigation">
    			<span class="navbar-toggler-icon"></span>
    		</button>
    		<div class="collapse navbar-collapse" id="navbarSupportedContent">

    			<div class="container text-end">
    				<ul class="navbar-nav justify-content-end">

    					<li class="nav-item"><button type="button"
    							class="btn nav-link" data-bs-toggle="modal"
    							data-bs-target="#add-product"><i class="fa-solid fa-plus fa-xs"></i>Add Product</button></li>
    					<li class="nav-item"><a class="nav-link" aria-current="page"
    						href="admin.jsp"><%=seller.getUserName()%></a></li>
    					<li class="nav-item"><a class="nav-link" aria-current="page"
    						href="LogoutServlet?user=seller"><i
    							class="fa-solid fa-user-slash fa-sm" style="color: #fafafa;"></i>&nbsp;Logout</a></li>
    				</ul>
    			</div>
    		</div>
    	</div>
    	<%
    	} else {
    	%>

    	<! SEEEEEEEEEEler-- end -->

	<!-- for all -->
	<div class="container">
		<a class="navbar-brand" href="index.jsp"><i
			class="fa-sharp fa-solid fa-house" style="color: #ffffff;"></i>&ensp;EazyDeals</a>
		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarSupportedContent"
			aria-controls="navbarSupportedContent" aria-expanded="false"
			aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>
		<div class="collapse navbar-collapse" id="navbarSupportedContent">
			<ul class="navbar-nav me-auto mb-2 mb-lg-0">
				<li class="nav-item"><a class="nav-link" href="products.jsp"
					role="button" aria-expanded="false"> Products </a>
				<li class="nav-item dropdown"><a
					class="nav-link dropdown-toggle" href="#" role="button"
					data-bs-toggle="dropdown" aria-expanded="false"> Category </a>
					<ul class="dropdown-menu">
						<li><a class="dropdown-item" href="products.jsp?category=0">All
								Products</a></li>
						<%
						for (Category c : categoryList) {
						%>
						<li><a class="dropdown-item"
							href="products.jsp?category=<%=c.getCategoryId()%>"><%=c.getCategoryName()%></a></li>
						<%
						}
						%>
					</ul></li>
			</ul>
			<form class="d-flex pe-5" role="search" action="products.jsp"
				method="get">
				<input name="search" class="form-control me-2" size="50"
					type="search" placeholder="Search for products" aria-label="Search"
					style="background-color: white !important;">
				<button class="btn btn-outline-light" type="submit">Search</button>
			</form>

			<!-- when user is logged in -->
			<%
			if (user != null) {
				CartDao cartDao = new CartDao(ConnectionProvider.getConnection());
				int cartCount = cartDao.getCartCountByUserId(user.getUserId());
			%>
			<ul class="navbar-nav ml-auto">
				<li class="nav-item active pe-3"><a
					class="nav-link position-relative" aria-current="page"
					href="cart.jsp"><i class="fa-solid fa-cart-shopping"
						style="color: #ffffff;"></i> &nbsp;Cart<span
						class="position-absolute top-1 start-0 translate-middle badge rounded-pill bg-danger"><%=cartCount%></span></a></li>
				<li class="nav-item active pe-3"><a class="nav-link"
					aria-current="page" href="profile.jsp"><%=user.getUserName()%></a></li>
				<li class="nav-item pe-3"><a class="nav-link"
					aria-current="page" href="LogoutServlet?user=user"><i
						class="fa-solid fa-user-slash" style="color: #fafafa;"></i>&nbsp;Logout</a></li>
			</ul>
			<%
			} else {
			%>
			<ul class="navbar-nav ml-auto">
				<li class="nav-item active pe-2"><a class="nav-link"
					aria-current="page" href="register.jsp"> <i
						class="fa-solid fa-user-plus" style="color: #ffffff;"></i>&nbsp;Register
				</a></li>
				<li class="nav-item pe-2"><a class="nav-link"
					aria-current="page" href="login.jsp"><i
						class="fa-solid fa-user-lock" style="color: #fafafa;"></i>&nbsp;Login</a></li>
				<li class="nav-item pe-2"><a class="nav-link"
					aria-current="page" href="adminlogin.jsp">&nbsp;Admin</a></li>
			</ul>

		</div>
	</div>
	<%
	}
	}
	%>
	<!-- end  -->
</nav>

