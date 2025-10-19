package buoi3;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "sigin-servlet", value = {"/sigin","/ket-qua-sigin"})
public class SiginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //super.doGet(req, resp);
        req.getRequestDispatcher("/buoi3/sigin.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //super.doPost(req, resp);
        //lấy dữ liệu từ form
        String hoten = req.getParameter("hoten");
        String ngaysinh = req.getParameter("ngaysinh");
        String sdt = req.getParameter("sdt");
        String gioiTinh = req.getParameter("gioiTinh");
        String diaChi = req.getParameter("diaChi");
        String quocGia = req.getParameter("quocGia");
        String[] monHoc = req.getParameterValues("monHoc");
        String[] soThich = req.getParameterValues("soThich");

        // Gửi dữ liệu sang JSP
        req.setAttribute("hoten", hoten);
        req.setAttribute("ngaysinh", ngaysinh);
        req.setAttribute("sdt", sdt);
        req.setAttribute("gioiTinh", gioiTinh);
        req.setAttribute("diaChi", diaChi);
        req.setAttribute("quocGia", quocGia);
        req.setAttribute("monHoc", monHoc);
        req.setAttribute("soThich", soThich);

        // Forward sang ket-qua.jsp để hiển thị
        req.getRequestDispatcher("/buoi3/ket-qua.jsp").forward(req, resp);

    }
}
