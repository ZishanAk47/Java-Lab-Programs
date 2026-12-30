<%@ page contentType="text/html; charset=UTF-8" import="java.time.*" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="header.jspf" %>
<c:set var="subjects" value="${['Java', 'DBMS', 'Operating Systems']}" />
<p>Today: <%= LocalDate.now() %>, server time: <%= LocalTime.now().withNano(0) %></p>
<p>Your browser: ${header['User-Agent']}</p>
<ul>
  <c:forEach var="s" items="${subjects}" varStatus="st">
     <li>${st.count}. ${s} <c:if test="${s == 'Java'}">(this course)</c:if></li>
  </c:forEach>
</ul>
<%@ include file="footer.jspf" %>
<%-- END OF PROGRAM --%>