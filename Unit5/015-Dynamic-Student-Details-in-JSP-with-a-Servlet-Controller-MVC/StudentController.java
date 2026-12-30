import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import college.model.Student;

@WebServlet("/student")
public class StudentController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res) throws ServletException, IOException {
        List<Student> list = List.of(new Student(101, "Asha", "CSE", 88), new Student(102,
                "Ravi", "IT", 76)); // model
        req.setAttribute("students", list);
        req.setAttribute("title", "Student Details");
        req.getRequestDispatcher("/WEB-INF/views/student.jsp").forward(req,
                res); // to the view
    }
} // END OF PROGRAM