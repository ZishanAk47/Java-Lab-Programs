<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, java.time.LocalDate, college.model.Student" %>
<html>
<body>
<h2>${title}</h2>
<p>Generated on <%= LocalDate.now() %></p>
<table border="1">
  <tr><th>Roll</th><th>Name</th><th>Branch</th><th>Marks</th></tr>
  <% for (Student s : (List<Student>) request.getAttribute("students")) { %>
  <tr><td><%= s.getRoll() %></td><td><%= s.getName() %></td>
       <td><%= s.getBranch() %></td><td><%= s.getMarks() %></td></tr>
  <% } %>
</table>
</body>
</html>
<%-- END OF FILE --%>









