<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*,com.loan.model.LoanApplication,com.loan.model.User" %>
<%
User user = (User) session.getAttribute("user");
if (user == null) {
    response.sendRedirect("login.jsp");
    return;
}
List<LoanApplication> loanList = (List<LoanApplication>) request.getAttribute("loanList");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Loan Status</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">

<h2 class="mb-4">Your Loan Applications</h2>

<table class="table table-bordered table-striped">
    <thead class="table-dark">
        <tr>
            <th>Loan Type</th>
            <th>Amount</th>
            <th>Tenure (Months)</th>
            <th>Status</th>
            <th>Applied Date</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody>
        <%
        if (loanList != null && !loanList.isEmpty()) {
            for (LoanApplication loan : loanList) {
        %>
        <tr>
            <td><%= loan.getLoanType() %></td>
            <td>₹ <%= loan.getAmount() %></td>
            <td><%= loan.getTenure() %></td>
            <td>
                <span class="badge 
                    <%= "APPROVED".equals(loan.getStatus()) ? "bg-success" :
                        "REJECTED".equals(loan.getStatus()) ? "bg-danger" : "bg-warning" %>">
                    <%= loan.getStatus() %>
                </span>
            </td>
            <td><%= loan.getAppliedDate() %></td>
            <td>
                <% if ("APPROVED".equals(loan.getStatus())) { %>
                    <a href="viewEmi.jsp?loanId=<%= loan.getId() %>" class="btn btn-info btn-sm">
                        View EMI
                    </a>
                <% } else { %>
                    <span class="text-muted">N/A</span>
                <% } %>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="6" class="text-center">No loan applications found.</td>
        </tr>
        <% } %>
    </tbody>
</table>

<a href="customerDashboard.jsp" class="btn btn-secondary">Back to Dashboard</a>

</body>
</html>
