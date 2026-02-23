<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="com.loan.model.User" %>
<%
User admin = (User) session.getAttribute("user");
if (admin == null || !"ADMIN".equals(admin.getRole())) {
    response.sendRedirect("login.jsp");
    return;
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dash board</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">

<div class="mb-4 text-center">
    <h2>Welcome, Admin 👨‍💼</h2>
    <p class="text-muted">Manage loan applications and EMI payments.</p>
</div>

<div class="row justify-content-center">

    <div class="col-md-4 mb-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">View Loan Applications</h5>
                <p class="card-text">Approve or reject user loans.</p>
                <a href="adminLoans.jsp" class="btn btn-primary w-100">View Loans</a>
            </div>
        </div>
    </div>

    <div class="col-md-4 mb-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">EMI Payment History</h5>
                <p class="card-text">View all EMI payment records.</p>
                <a href="adminPayment.jsp" class="btn btn-success w-100">View Payments</a>
            </div>
        </div>
    </div>

    <div class="col-md-4 mb-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">Logout</h5>
                <p class="card-text">Exit admin account securely.</p>
                <a href="logout.jsp" class="btn btn-danger w-100">Logout</a>
            </div>
        </div>
    </div>

</div>

</body>
</html>
