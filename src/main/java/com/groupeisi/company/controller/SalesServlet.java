package com.groupeisi.company.controller;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.service.ProductService;
import com.groupeisi.company.service.SalesService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

public class SalesServlet extends HttpServlet {

    private static final Logger LOGGER = Logger.getLogger(SalesServlet.class.getName());

    private SalesService salesService;
    private ProductService productService;

    @Override
    public void init() {
        this.salesService = new SalesService();
        this.productService = new ProductService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOGGER.info("GET /app/sales");
        List<SalesDto> sales = salesService.getAll();
        List<ProductDto> products = productService.getAllProducts();
        req.setAttribute("sales", sales);
        req.setAttribute("products", products);
        req.getRequestDispatcher("/WEB-INF/views/sales.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOGGER.info("POST /app/sales");

        String productRef = req.getParameter("productRef");
        String quantityStr = req.getParameter("quantity");
        String dateStr = req.getParameter("dateP");

        double quantity = 0;
        try {
            quantity = Double.parseDouble(quantityStr);
        } catch (NumberFormatException e) {
            LOGGER.warning("Invalid quantity for sale: " + quantityStr);
        }

        Date date = null;
        if (dateStr != null && !dateStr.isEmpty()) {
            try {
                date = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
            } catch (ParseException e) {
                LOGGER.warning("Invalid date for sale: " + dateStr);
            }
        }

        SalesDto dto = new SalesDto();
        dto.setProductRef(productRef);
        dto.setQuantity(quantity);
        dto.setDateP(date);

        salesService.add(dto);
        resp.sendRedirect(req.getContextPath() + "/app/sales");
    }
}

