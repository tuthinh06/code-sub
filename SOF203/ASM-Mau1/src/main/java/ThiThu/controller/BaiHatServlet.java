package ThiThu.controller;


import ThiThu.entity.BaiHat;
import ThiThu.repository.BaiHatRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "BaiHatServlet", value = {
        "/hien-thi/song-list"
})
public class BaiHatServlet extends HttpServlet {
    private BaiHatRepository repo = new BaiHatRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<BaiHat> lstBH = repo.getAll();
        req.setAttribute("lstBH", lstBH);
        req.getRequestDispatcher("/hien-thi/song-list.jsp").forward(req,resp);
    }
}
