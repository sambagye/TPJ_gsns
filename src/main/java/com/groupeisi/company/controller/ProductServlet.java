package com.groupeisi.company.controller;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.service.ProductService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;

public class ProductServlet extends HttpServlet {

    private static final Logger LOGGER = Logger.getLogger(ProductServlet.class.getName());
    private ProductService productService;

    @Override
    public void init() {
        this.productService = new ProductService();
        LOGGER.info("ProductServlet initialized");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOGGER.info("GET /app/products");
        List<ProductDto> products = productService.getAllProducts();
        req.setAttribute("products", products);
        req.getRequestDispatcher("/WEB-INF/views/products.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOGGER.info("POST /app/products");
        String ref = req.getParameter("ref");
        String name = req.getParameter("name");
        String stockStr = req.getParameter("stock");

        double stock = 0;
        try {
            stock = Double.parseDouble(stockStr);
        } catch (NumberFormatException e) {
            LOGGER.warning("Invalid stock value: " + stockStr);
        }

        ProductDto dto = new ProductDto();
        dto.setRef(ref);
        dto.setName(name);
        dto.setStock(stock);

        productService.addProduct(dto);
        resp.sendRedirect(req.getContextPath() + "/app/products");
    }
}

