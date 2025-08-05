package ra.com.business;

import ra.com.dao.CategoryDAO;
import ra.com.dao.imp.CategoryDAOImp;
import ra.com.entity.Category;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "CategoryServlet", value = "/CategoryServlet")
public class CategoryServlet extends HttpServlet {
    /*
     * DI - Dependency Injection
     * */
    private final CategoryDAO categoryDAO;

    public CategoryServlet() {
        categoryDAO = new CategoryDAOImp();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action.equals("findAll")) {
            findAllCategories(request, response);
        } else if (action.equals("initUpdate")) {
            //Lấy thông danh mục theo id
            int catalogId = Integer.parseInt(request.getParameter("catalogId"));
            Category catalog = categoryDAO.findById(catalogId);
            request.setAttribute("catalog", catalog);
            request.getRequestDispatcher("/views/updateCatalog.jsp").forward(request, response);
        } else if (action.equals("Delete")) {
            int catalogId = Integer.parseInt(request.getParameter("catalogId"));
            boolean result = categoryDAO.delete(catalogId);
            if (result) {
                findAllCategories(request, response);
            } else {
                request.getRequestDispatcher("views/error.jsp").forward(request, response);
            }
        }

    }

    public void findAllCategories(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Category> listCategories = categoryDAO.findAll();
        //1. add dữ liệu vào request
        request.setAttribute("listCategories", listCategories);
        //2. forward toàn bộ request và response sang trang categories.jsp
        request.getRequestDispatcher("views/categories.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action.equals("Create")) {
            //Thực hiện thêm mới danh
            //B1: Lấy dữ liệu form submit lên server
            Category catalog = new Category();
            catalog.setCatalogName(request.getParameter("catalogName"));
            catalog.setDescription(request.getParameter("description"));
            catalog.setStatus(Boolean.parseBoolean(request.getParameter("status")));
            //B2: gọi sang dao thực hiện thêm mới
            boolean result = categoryDAO.save(catalog);
            //B3: xử lý kết quả trả về
            if (result) {
                findAllCategories(request, response);
            } else {
                request.getRequestDispatcher("views/error.jsp").forward(request, response);
            }
        } else if (action.equals("Update")) {
            //Thực hiện cập nhật dữ liệu
            //B1: lấy dữ liệu trên form
            Category catalog = new Category();
            catalog.setCatalogId(Integer.parseInt(request.getParameter("catalogId")));
            catalog.setCatalogName(request.getParameter("catalogName"));
            catalog.setDescription(request.getParameter("description"));
            catalog.setStatus(Boolean.parseBoolean(request.getParameter("status")));
            //B2: gọi sang DAO thực hiện cập nhật
            boolean result = categoryDAO.update(catalog);
            //B3: Xử lý kết quả trả về
            if (result) {
                findAllCategories(request, response);
            } else {
                request.getRequestDispatcher("views/error.jsp").forward(request, response);
            }

        }
    }
}