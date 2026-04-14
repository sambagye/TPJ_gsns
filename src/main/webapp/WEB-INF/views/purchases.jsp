<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.groupeisi.company.dto.ProductDto" %>
<%@ page import="com.groupeisi.company.dto.PurchasesDto" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>GestionStock - Achats</title>
    <style>
        * { box-sizing: border-box; }
        body {
            margin: 0;
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
            background-color: #0f172a;
            color: #e5e7eb;
        }
        .page { min-height: 100vh; display: flex; flex-direction: column; }
        .topbar {
            display: flex;
            align-items: center;
            justify-content: space-between;
            padding: 12px 20px;
            border-bottom: 1px solid rgba(148, 163, 184, 0.25);
            background: rgba(15, 23, 42, 0.96);
            backdrop-filter: blur(8px);
        }
        .topbar-title { font-size: 15px; font-weight: 500; }
        .topbar-links a {
            font-size: 12px;
            color: #9ca3af;
            text-decoration: none;
            margin-left: 10px;
        }
        .topbar-links a:hover { color: #e5e7eb; }
        .content { padding: 18px 22px 22px; }
        .page-title { font-size: 18px; font-weight: 600; margin-bottom: 12px; }
        .cards {
            display: grid;
            grid-template-columns: minmax(260px, 340px) minmax(0, 1fr);
            gap: 16px;
        }
        .card {
            background: #020617;
            border-radius: 14px;
            padding: 14px 14px 16px;
            border: 1px solid rgba(148, 163, 184, 0.4);
        }
        .card-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 10px;
        }
        .card-title { font-size: 14px; font-weight: 500; }
        .card-subtitle { font-size: 12px; color: #9ca3af; }
        .form-group { margin-bottom: 10px; }
        label {
            display: block;
            font-size: 12px;
            margin-bottom: 4px;
            color: #9ca3af;
        }
        input[type="number"],
        input[type="date"],
        select {
            width: 100%;
            padding: 8px 10px;
            border-radius: 8px;
            border: 1px solid #374151;
            background: #020617;
            color: #e5e7eb;
            font-size: 13px;
        }
        input:focus,
        select:focus {
            outline: none;
            border-color: #38bdf8;
            box-shadow: 0 0 0 1px rgba(56,189,248,0.6);
        }
        .btn-primary {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            padding: 8px 14px;
            border-radius: 999px;
            border: none;
            background: linear-gradient(135deg, #22c55e, #16a34a);
            color: #0f172a;
            font-size: 13px;
            font-weight: 600;
            cursor: pointer;
            margin-top: 4px;
        }
        .btn-primary:hover { filter: brightness(1.05); }
        table {
            width: 100%;
            border-collapse: collapse;
            font-size: 13px;
            margin-top: 4px;
        }
        th, td {
            padding: 8px 10px;
            border-bottom: 1px solid #111827;
        }
        th {
            text-align: left;
            font-size: 12px;
            color: #9ca3af;
        }
        tr:nth-child(even) td { background-color: #020617; }
        .empty { font-size: 12px; color: #6b7280; }
        .footer-actions {
            margin-top: 14px;
            text-align: right;
        }
        .btn-secondary {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            padding: 6px 12px;
            border-radius: 999px;
            border: 1px solid #4b5563;
            background: transparent;
            color: #e5e7eb;
            font-size: 12px;
            text-decoration: none;
        }
        .btn-secondary:hover {
            background-color: #111827;
        }
        @media (max-width: 800px) {
            .cards { grid-template-columns: 1fr; }
        }
    </style>
</head>
<body>
<div class="page">
    <header class="topbar">
        <div class="topbar-title">Gestion des achats</div>
        <div class="topbar-links">
            <a href="<%= request.getContextPath() %>/welcome">Tableau de bord</a>
        </div>
    </header>

    <section class="content">
        <div class="page-title">Achats</div>
        <div class="cards">
            <div class="card">
                <div class="card-header">
                    <div>
                        <div class="card-title">Enregistrer un achat</div>
                        <div class="card-subtitle">Sélectionnez un produit, une quantité et une date.</div>
                    </div>
                </div>
                <form method="post" action="<%= request.getContextPath() %>/app/purchases">
                    <div class="form-group">
                        <label for="productRef">Produit</label>
                        <select id="productRef" name="productRef" required>
                            <option value="">Choisir un produit…</option>
                            <%
                                List<ProductDto> products = (List<ProductDto>) request.getAttribute("products");
                                if (products != null) {
                                    for (ProductDto p : products) {
                            %>
                            <option value="<%= p.getRef() %>"><%= p.getRef() %> - <%= p.getName() %></option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>
                    <div class="form-group">
                        <label for="quantity">Quantité</label>
                        <input type="number" step="0.01" id="quantity" name="quantity" required/>
                    </div>
                    <div class="form-group">
                        <label for="dateP">Date</label>
                        <input type="date" id="dateP" name="dateP"/>
                    </div>
                    <button type="submit" class="btn-primary">Enregistrer l’achat</button>
                </form>
            </div>

            <div class="card">
                <div class="card-header">
                    <div>
                        <div class="card-title">Historique des achats</div>
                        <div class="card-subtitle">Liste des entrées de stock enregistrées.</div>
                    </div>
                </div>
                <table>
                    <thead>
                    <tr>
                        <th>ID</th>
                        <th>Date</th>
                        <th>Produit</th>
                        <th>Quantité</th>
                    </tr>
                    </thead>
                    <tbody>
                    <%
                        List<PurchasesDto> purchases = (List<PurchasesDto>) request.getAttribute("purchases");
                        if (purchases != null && !purchases.isEmpty()) {
                            for (PurchasesDto a : purchases) {
                    %>
                    <tr>
                        <td><%= a.getId() %></td>
                        <td><%= a.getDateP() %></td>
                        <td><%= a.getProductRef() %></td>
                        <td><%= a.getQuantity() %></td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="4" class="empty">Aucun achat enregistré.</td>
                    </tr>
                    <%
                        }
                    %>
                    </tbody>
                </table>
            </div>
        </div>
        <div class="footer-actions">
            <a href="<%= request.getContextPath() %>/welcome" class="btn-secondary">← Retour au tableau de bord</a>
        </div>
    </section>
</div>
</body>
</html>

