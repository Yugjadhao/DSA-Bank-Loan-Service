
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Loan Applications</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<%@ include file="nav.jsp" %>

<main>

    <div class="heading">
        <h1>Loan Applications</h1>

        <a class="button"
           href="${pageContext.request.contextPath}/applications/new">
            + New Application
        </a>
    </div>

    <!-- Search Section -->
    <form method="get"
          action="${pageContext.request.contextPath}/applications"
          class="search-box">

        <div>
            <label>Search by Applicant Name</label>
            <input type="text"
                   name="name"
                   placeholder="Enter applicant name"
                   value="${searchName}">
        </div>

        <div>
            <label>Search by Loan Type</label>

            <select name="loanType">
                <option value="">All Loan Types</option>

                <option value="Personal Loan"
                    ${searchLoanType == 'Personal Loan' ? 'selected' : ''}>
                    Personal Loan
                </option>

                <option value="Home Loan"
                    ${searchLoanType == 'Home Loan' ? 'selected' : ''}>
                    Home Loan
                </option>

                <option value="Car Loan"
                    ${searchLoanType == 'Car Loan' ? 'selected' : ''}>
                    Car Loan
                </option>

                <option value="Business Loan"
                    ${searchLoanType == 'Business Loan' ? 'selected' : ''}>
                    Business Loan
                </option>
            </select>
        </div>

        <button type="submit">Search</button>

        <a class="button reset-btn"
           href="${pageContext.request.contextPath}/applications">
            Reset
        </a>

    </form>

    <!-- Applications Table -->
    <table>

        <tr>
            <th>ID</th>
            <th>Applicant</th>
            <th>Phone</th>
            <th>Loan Type</th>
            <th>Amount</th>
            <th>Status</th>
            <th>Update Status</th>
        </tr>

        <c:forEach items="${applications}" var="a">

            <tr>
                <td>${a.id}</td>
                <td>${a.applicantName}</td>
                <td>${a.phone}</td>
                <td>${a.loanType}</td>
                <td>₹${a.loanAmount}</td>
                <td>
                    <span class="status">${a.status}</span>
                </td>

                <td>
                    <form class="inline"
                          method="post"
                          action="${pageContext.request.contextPath}/applications/status">

                        <input type="hidden"
                               name="id"
                               value="${a.id}">

                        <select name="status">
                            <option value="PENDING">PENDING</option>
                            <option value="APPROVED">APPROVED</option>
                            <option value="REJECTED">REJECTED</option>
                        </select>

                        <button class="small" type="submit">
                            Save
                        </button>

                    </form>
                </td>
            </tr>

        </c:forEach>

        <c:if test="${empty applications}">
            <tr>
                <td colspan="7" style="text-align:center;">
                    No applications found.
                </td>
            </tr>
        </c:if>

    </table>

</main>

</body>
</html>
