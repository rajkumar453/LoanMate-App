<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, com.loan.model.EmiSchedule, com.loan.model.User" %>
<%
User user = (User) session.getAttribute("user");
if (user == null) {
    response.sendRedirect("login.jsp");
    return;
}
List<EmiSchedule> emiList = (List<EmiSchedule>) request.getAttribute("emiList");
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
            <th>EMI Amount</th>
            <th>Due Date</th>
            <th>Status</th>
            <th>Paid Date</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody>
        <%
        if (emiList != null && !emiList.isEmpty()) {
            for (EmiSchedule emi : emiList) {
        %>
        <tr>
            <td><%= emi.getEmiAmount() %></td>
            <td><%= emi.getDueDate() %></td>
            <td><%= emi.getStatus() %></td>
            <td><%= emi.getPaidDate() == null ? "-" : emi.getPaidDate() %></td>
            <td>
                <%
                if ("PENDING".equals(emi.getStatus())) {
                %>
                <form action="PayEmiController" method="post">
                    <input type="hidden" name="emiId" value="<%= emi.getId() %>">
                    <button type="submit" class="btn btn-success btn-sm">Pay</button>
                </form>
                <%
                } else {
                %>
                <span class="badge bg-success">Paid</span>
                <%
                }
                %>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="5" class="text-center">No EMI records found.</td>
        </tr>
        <% } %>
    </tbody>
</table>
<a href="customerDashboard.jsp" class="btn btn-secondary">Back</a>
</body>
</html>
