<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="com.loan.model.User" %>
<%
User user = (User) session.getAttribute("user");
if (user == null) {
    response.sendRedirect("login.jsp");
    return;
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>Customer Dash board</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">

<div class="mb-4 text-center">
    <h2>Welcome, <%= user != null ? user.getName() : "User" %> 👋</h2>
    <p class="text-muted">Manage your loans and EMIs from here.</p>
</div>

<div class="row justify-content-center">

    <div class="col-md-4 mb-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">Apply for Loan</h5>
                <p class="card-text">Submit a new loan application.</p>
                <a href="applyLoan.jsp" class="btn btn-primary w-100">Apply Loan</a>
            </div>
        </div>
    </div>

    <div class="col-md-4 mb-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">View Loan Status</h5>
                <p class="card-text">Check your loan approval status.</p>
                <a href="loanStatus.jsp" class="btn btn-info w-100">View Status</a>
            </div>
        </div>
    </div>

    <div class="col-md-4 mb-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">Logout</h5>
                <p class="card-text">Securely exit your account.</p>
                <a href="logout.jsp" class="btn btn-danger w-100">Logout</a>
            </div>
        </div>
    </div>

</div>

</body>
</html>
