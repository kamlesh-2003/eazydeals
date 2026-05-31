<%@page import="com.eazydeals.entities.Admin"%>
<%@page import="com.eazydeals.entities.User"%>
<%@page import="com.eazydeals.entities.Seller"%>

<%
User user = (User) session.getAttribute("activeUser");
Admin admin = (Admin) session.getAttribute("activeAdmin");
Seller seller = (Seller) session.getAttribute("activeSeller");
%>

<style>
.navbar {
    padding: 12px 0;
    background: linear-gradient(90deg, #1f1c2c, #928dab);
    box-shadow: 0 4px 15px rgba(0,0,0,0.25);
}

.navbar-brand {
    font-size: 1.5rem;
    font-weight: 700;
    color: #ffffff !important;
    letter-spacing: 1px;
}

.navbar-toggler {
    border: none;
}

.navbar-toggler:focus {
    box-shadow: none;
}
</style>

<nav class="navbar navbar-expand-lg navbar-dark">

    <!-- ADMIN NAVBAR -->
    <%
    if(admin != null){
    %>

    <div class="container">
        <a class="navbar-brand" href="admin.jsp">
            <i class="fa-sharp fa-solid fa-house"></i>
            &ensp;EazyDeals
        </a>
    </div>

    <%
    } else if(seller != null){
    %>

    <!-- SELLER NAVBAR -->

    <div class="container">
        <a class="navbar-brand" href="seller-dashboard.jsp">
            <i class="fa-sharp fa-solid fa-house"></i>
            &ensp;EazyDeals
        </a>
    </div>

    <%
    } else {
    %>

    <!-- USER NAVBAR -->

    <div class="container">
        <a class="navbar-brand" href="index.jsp">
            <i class="fa-sharp fa-solid fa-house"></i>
            &ensp;EazyDeals
        </a>
    </div>

    <%
    }
    %>

</nav>