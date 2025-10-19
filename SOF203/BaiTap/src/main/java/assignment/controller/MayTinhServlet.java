package assignment.controller;

import assignment.entity.MayTinh;
import assignment.repository.MayTinhRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "MayTinhServlet", value = "/may-tinh/hien-thi")

public class MayTinhServlet extends HttpServlet {

    private MayTinhRepository repo = new MayTinhRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<MayTinh> ds = repo.getAll();
        req.setAttribute("listMT", ds);

        // Chuyển đến file JSP để hiển thị
        req.getRequestDispatcher("/may-tinh/hien-thi.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/maytinh/add")) {
            String ten = request.getParameter("ten");
            double gia = Double.parseDouble(request.getParameter("gia"));
            String boNho = request.getParameter("boNho");
            String mauSac = request.getParameter("mauSac");
            String hang = request.getParameter("hang");
            String mieuTa = request.getParameter("mieuTa");

            MayTinh mt = new MayTinh();
            repo.insert(mt);
        }

        response.sendRedirect(request.getContextPath() + "/maytinh/get-all");
    }
}
