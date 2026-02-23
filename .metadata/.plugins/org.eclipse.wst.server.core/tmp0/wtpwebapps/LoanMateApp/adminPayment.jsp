<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*,com.loan.model.PaymentRecord, com.loan.model.User" %>
<%
User admin = (User) session.getAttribute("user");
if (admin == null || !"ADMIN".equals(admin.getRole())) {
    response.sendRedirect("login.jsp");
    return;
}
List<PaymentRecord> paymentList = (List<PaymentRecord>) request.getAttribute("paymentList");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin - EMI Payments</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">
<h2>EMI Payment History</h2>

<table class="table table-bordered table-striped">
    <thead>
        <tr>
            <th>User</th>
            <th>Loan ID</th>
            <th>EMI ID</th>
            <th>Amount</th>
            <th>Due Date</th>
            <th>Payment Date</th>
            <th>Status</th>
        </tr>
    </thead>
    <tbody>
        <%
        if (paymentList != null && !paymentList.isEmpty()) {
            for (PaymentRecord p : paymentList) {
        %>
        <tr>
            <td><%= p.getUserName() %></td>
            <td><%= p.getLoanId() %></td>
            <td><%= p.getEmiId() %></td>
            <td><%= p.getEmiAmount() %></td>
            <td><%= p.getDueDate() %></td>
            <td><%= p.getPaymentDate() != null ? p.getPaymentDate() : "—" %></td>
            <td>
                <span class="badge 
                    <%= "PAID".equals(p.getStatus()) ? "bg-success" : "bg-warning" %>">
                    <%= p.getStatus() %>
                </span>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="7" class="text-center">No payment records found.</td>
        </tr>
        <% } %>
    </tbody>
</table>

<a href="adminDashboard.jsp" class="btn btn-secondary">Back</a>
</body>
</html>
