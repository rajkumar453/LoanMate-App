<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*,com.loan.model.Emi, com.loan.model.User" %>
<%
User user = (User) session.getAttribute("user");
if (user == null) {
    response.sendRedirect("login.jsp");
    return;
}
List<Emi> emiList = (List<Emi>) request.getAttribute("emiList");
%>
<!DOCTYPE html>
<html>
<head>
    <title>EMI Schedule</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">
<h2>EMI Schedule</h2>

<table class="table table-bordered">
    <thead>
        <tr>
            <th>EMI No</th>
            <th>Amount</th>
            <th>Due Date</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody>
        <%
        if (emiList != null && !emiList.isEmpty()) {
            for (Emi emi : emiList) {
        %>
        <tr>
            <td><%= emi.getEmiNumber() %></td>
            <td><%= emi.getEmiAmount() %></td>
            <td><%= emi.getDueDate() %></td>
            <td>
                <span class="badge 
                    <%= "PAID".equals(emi.getStatus()) ? "bg-success" : "bg-warning" %>">
                    <%= emi.getStatus() %>
                </span>
            </td>
            <td>
                <% if (!"PAID".equals(emi.getStatus())) { %>
                    <form action="PayEmiController" method="post" style="display:inline;">
                        <input type="hidden" name="emiId" value="<%= emi.getEmiId() %>">
                        <input type="hidden" name="loanId" value="<%= emi.getLoanId() %>">
                        <button type="submit" class="btn btn-success btn-sm">Pay Now</button>
                    </form>
                <% } else { %>
                    Paid on <%= emi.getPaymentDate() %>
                <% } %>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="5" class="text-center">No EMI schedule found.</td>
        </tr>
        <% } %>
    </tbody>
</table>

<a href="loanStatus.jsp" class="btn btn-secondary">Back</a>
</body>
</html>
