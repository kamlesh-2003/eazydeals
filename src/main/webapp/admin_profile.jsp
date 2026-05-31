<%@page import="com.eazydeals.dao.AdminDao"%>
<%@page import="com.eazydeals.entities.Admin"%>
<%@page import="com.eazydeals.entities.Message"%>
<%@page import="com.eazydeals.helper.ConnectionProvider"%>
<%@page errorPage="error_exception.jsp"%>

<%
Admin activeAdmin = (Admin) session.getAttribute("activeAdmin");

if (activeAdmin == null) {

    Message message = new Message(
        "You are not logged in! Login first!!",
        "error",
        "alert-danger"
    );

    session.setAttribute("message", message);

    response.sendRedirect("adminlogin.jsp");
    return;
}

AdminDao adminDao = new AdminDao(ConnectionProvider.getConnection());

Admin adminData = adminDao.getAdminByEmail(activeAdmin.getEmail());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Admin Profile</title>

<%@include file="Components/common_css_js.jsp"%>

<style>

body{
    background:#f5f5f5;
}

.profile-card{
    border-radius:15px;
    box-shadow:0px 0px 10px lightgray;
}

.profile-img{
    width:150px;
    height:150px;
    border-radius:50%;
}

.table th{
    width:30%;
}

</style>

</head>

<body>

<%@include file="Components/navbar.jsp"%>

<div class="container mt-5 mb-5">

    <div class="row justify-content-center">

        <div class="col-md-8">

            <div class="card profile-card">

                <div class="card-body">

                    <div class="text-center">

                        <img src="Images/admin.png"
                             class="profile-img img-fluid mb-3">

                        <h2>
                            <%=adminData.getName()%>
                        </h2>

                    </div>

                    <table class="table table-bordered mt-4">

                        <tr>
                            <th>ID</th>
                            <td>
                                <%=adminData.getId()%>
                            </td>
                        </tr>

                        <tr>
                            <th>Name</th>
                            <td>
                                <%=adminData.getName()%>
                            </td>
                        </tr>

                        <tr>
                            <th>Email</th>
                            <td>
                                <%=adminData.getEmail()%>
                            </td>
                        </tr>

                        <tr>
                            <th>Phone</th>
                            <td>
                                <%=adminData.getPhone()%>
                            </td>
                        </tr>

                        <tr>
                            <th>Gender</th>
                            <td>
                                <%=adminData.getGender()%>
                            </td>
                        </tr>

                        <tr>
                            <th>Address</th>
                            <td>
                                <%=adminData.getAddress()%>
                            </td>
                        </tr>

                    </table>

                    <div class="text-center">

                        <a href="admin.jsp"
                           class="btn btn-primary">

                           Back To Dashboard

                        </a>

                    </div>

                </div>

            </div>

        </div>

    </div>

</div>

</body>
</html>