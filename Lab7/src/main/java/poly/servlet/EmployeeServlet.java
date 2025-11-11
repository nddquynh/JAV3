package poly.servlet;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import poly.dao.EmployeeDAO;
import poly.dao.EmployeeDAOImpl;
import poly.entity.Employee;

@MultipartConfig
@WebServlet({
    "/employee/index",
    "/employee/edit/*",
    "/employee/create",
    "/employee/update",
    "/employee/delete",
    "/employee/reset"
})
public class EmployeeServlet extends HttpServlet {

    private EmployeeDAO dao = new EmployeeDAOImpl();
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        Employee form = new Employee();

        // ========== Populate các field trừ birthday ==========
        Map<String, String[]> params = new HashMap<>(req.getParameterMap());
        params.remove("birthday"); // loại bỏ birthday để tránh BeanUtils lỗi
        try {
            BeanUtils.populate(form, params);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ========== Xử lý birthday thủ công ==========
        String birthdayStr = req.getParameter("birthday");
        if (birthdayStr != null && !birthdayStr.isEmpty()) {
            try {
                Date birthday = sdf.parse(birthdayStr);
                form.setBirthday(birthday);
            } catch (ParseException e) {
                req.setAttribute("error", "Ngày sinh không hợp lệ!");
                form.setBirthday(null);
            }
        }

        // ========== Xử lý các action ==========
        String path = req.getServletPath();
        switch (path) {
            case "/employee/edit":
                handleEdit(req, form);
                break;

            case "/employee/create":
                handleCreate(req, form);
                form = new Employee(); // reset form
                break;

            case "/employee/update":
                handleUpdate(req, form);
                break;

            case "/employee/delete":
                dao.deleteById(form.getId());
                form = new Employee(); // reset form
                break;

            case "/employee/reset":
            case "/employee/index":
            default:
                form = new Employee(); // reset mặc định
                break;
        }

        req.setAttribute("item", form);
        List<Employee> list = dao.findAll();
        req.setAttribute("list", list);

        req.getRequestDispatcher("/employee.jsp").forward(req, resp);
    }

    // ======================= HANDLER METHODS =======================

    private void handleEdit(HttpServletRequest req, Employee form) {
        String id = req.getPathInfo(); // /id
        if (id != null && id.length() > 1) {
            id = id.substring(1);
            Employee e = dao.findById(id);
            if (e != null) {
                form.setId(e.getId());
                form.setFullname(e.getFullname());
                form.setPassword(e.getPassword());
                form.setPhoto(e.getPhoto());
                form.setGender(e.isGender());
                form.setBirthday(e.getBirthday());
                form.setSalary(e.getSalary());
                form.setDepartmentId(e.getDepartmentId());
            } else {
                form = new Employee();
                req.setAttribute("error", "Employee not found");
            }
        }
    }

    private void handleCreate(HttpServletRequest req, Employee form) throws IOException, ServletException {
        uploadPhoto(req, form);
        dao.create(form);
    }

    private void handleUpdate(HttpServletRequest req, Employee form) throws IOException, ServletException {
        uploadPhoto(req, form);
        dao.update(form);
    }

    private void uploadPhoto(HttpServletRequest req, Employee form) throws IOException, ServletException {
        Part photoPart = req.getPart("photo_file");
        if (photoPart != null && photoPart.getSize() > 0) {
            String realPath = req.getServletContext().getRealPath("/uploads");
            File dir = new File(realPath);
            if (!dir.exists()) dir.mkdirs();

            String fileName = Path.of(photoPart.getSubmittedFileName()).getFileName().toString();
            photoPart.write(realPath + File.separator + fileName);

            form.setPhoto(fileName);
        }
    }
}
