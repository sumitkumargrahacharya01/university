package servlet;

import dao.StudentDAO;
import model.Address;
import model.Student;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class StudentServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getServletPath();

        if ("/addStudent".equals(action)) {
            String name = req.getParameter("name");
            String ageParam = req.getParameter("age");

            int age = 0;
            if (ageParam != null && !ageParam.isEmpty()) {
                try {
                    age = Integer.parseInt(ageParam);
                } catch (NumberFormatException e) {
                    age = 0;
                }
            }

            String city = req.getParameter("city");
            String state = req.getParameter("state");
            String pincode = req.getParameter("pincode");

            Address address = new Address();
            address.setCity(city);
            address.setState(state);
            address.setPincode(pincode);

            Student s = new Student();
            s.setName(name);
            s.setAge(age);
            s.setAddress(address);

            dao.saveStudent(s);

            res.sendRedirect(req.getContextPath() + "/viewStudents");
        } else {
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getServletPath();

        if ("/viewStudents".equals(action)) {
            List<Student> list = dao.getAllStudents();
            req.setAttribute("students", list);
            RequestDispatcher rd = req.getRequestDispatcher("viewStudent.jsp");
            rd.forward(req, res);
        } else {
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}