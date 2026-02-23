<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*,com.loan.model.LoanApplication,com.loan.model.User" %>
<%
User admin = (User) session.getAttribute("user");
if (admin == null || !"ADMIN".equals(admin.getRole())) {
    response.sendRedirect("login.jsp");
    return;
}

List<LoanApplication> loanList = (List<LoanApplication>) request.getAttribute("loanList");
%>
<!DOCTYPE html>
<html>
<head>
    <title>All Loan Applications</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">

<h2 class="mb-4">All Loan Applications</h2>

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
                <% if ("PENDING".equals(loan.getStatus())) { %>
                    <form action="ApproveLoanController" method="post" class="d-flex gap-2">
                        <input type="hidden" name="loanId" value="<%= loan.getId() %>">

                        <select name="status" class="form-select form-select-sm" required>
                            <option value="">Action</option>
                            <option value="APPROVED">Approve</option>
                            <option value="REJECTED">Reject</option>
                        </select>

                        <input type="number" name="interestRate" step="0.01"
                               placeholder="Interest %" class="form-control form-control-sm" required>

                        <button type="submit" class="btn btn-success btn-sm">Submit</button>
                    </form>
                <% } else { %>
                    <span class="text-muted">Processed</span>
                <% } %>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="7" class="text-center">No loan applications found.</td>
        </tr>
        <% } %>
    </tbody>
</table>

<a href="adminDashboard.jsp" class="btn btn-secondary">Back to Dashboard</a>

</body>
</html>
