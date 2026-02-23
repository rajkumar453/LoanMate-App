<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Loan And EMI Management System</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">

<div class="text-center mb-5">
    <h1 class="fw-bold">Loan And EMI Management System</h1>
    <p class="lead">Apply for loans, track EMI, and manage payments easily.</p>
</div>

<div class="row justify-content-center">
    <div class="col-md-4 mb-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">New User</h5>
                <p class="card-text">Create a new account</p>
                <a href="register.jsp" class="btn btn-primary w-100">Register</a>
            </div>
        </div>
    </div>

    <div class="col-md-4 mb-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">Existing User</h5>
                <p class="card-text">Login to your account</p>
                <a href="login.jsp" class="btn btn-success w-100">Login</a>
            </div>
        </div>
    </div>

    <div class="col-md-4 mb-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">Admin Panel</h5>
                <p class="card-text">Login as administrator</p>
                <a href="adminDashboard.jsp" class="btn btn-danger w-100">Admin Login</a>
            </div>
        </div>
    </div>
</div>

</body>
</html>
