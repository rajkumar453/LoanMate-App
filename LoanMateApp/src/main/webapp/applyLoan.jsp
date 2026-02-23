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
    <title>Apply for Loan</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">

<div class="row justify-content-center">
    <div class="col-md-6">
        <div class="card shadow">
            <div class="card-header bg-primary text-white text-center">
                <h4>Loan Application Form</h4>
            </div>
            <div class="card-body">

                <form action="ApplyLoanController" method="post">
                    <input type="hidden" name="userId" value="<%= user.getId() %>">

                    <div class="mb-3">
                        <label class="form-label">Loan Type</label>
                        <select name="loanType" class="form-select" required>
                            <option value="">-- Select Loan Type --</option>
                            <option value="Home Loan">Home Loan</option>
                            <option value="Education Loan">Education Loan</option>
                            <option value="Personal Loan">Personal Loan</option>
                            <option value="Car Loan">Car Loan</option>
                        </select>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Loan Amount</label>
                        <input type="number" name="amount" class="form-control" min="1000" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Tenure (in months)</label>
                        <input type="number" name="tenure" class="form-control" min="1" required>
                    </div>

                    <div class="d-grid">
                        <button type="submit" class="btn btn-success">Submit Application</button>
                    </div>
                </form>

                <div class="text-center mt-3">
                    <a href="customerDashboard.jsp">Back to Dash board</a>
                </div>

            </div>
        </div>
    </div>
</div>

</body>
</html>
