<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>GestionStock - Tableau de bord</title>
    <style>
        * { box-sizing: border-box; }
        body {
            margin: 0;
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
            background-color: #0f172a;
            color: #e5e7eb;
        }
        .layout {
            display: grid;
            grid-template-columns: 260px 1fr;
            min-height: 100vh;
        }
        .sidebar {
            background: linear-gradient(180deg, #020617, #0b1120);
            border-right: 1px solid rgba(148, 163, 184, 0.2);
            padding: 20px 18px;
        }
        .logo {
            display: flex;
            align-items: center;
            gap: 10px;
            margin-bottom: 24px;
        }
        .logo-icon {
            width: 32px;
            height: 32px;
            border-radius: 10px;
            background: linear-gradient(135deg, #0ea5e9, #22c55e);
            display: flex;
            align-items: center;
            justify-content: center;
            font-weight: 700;
            font-size: 16px;
            color: #0f172a;
        }
        .logo-text {
            font-size: 18px;
            font-weight: 700;
        }
        .nav-section-title {
            font-size: 11px;
            text-transform: uppercase;
            letter-spacing: 0.08em;
            color: #6b7280;
            margin: 10px 0 6px;
        }
        .nav {
            list-style: none;
            padding: 0;
            margin: 0;
        }
        .nav-item {
            margin-bottom: 4px;
        }
        .nav-link {
            display: flex;
            align-items: center;
            gap: 10px;
            padding: 8px 10px;
            border-radius: 8px;
            color: #e5e7eb;
            text-decoration: none;
            font-size: 14px;
        }
        .nav-link:hover {
            background-color: rgba(148, 163, 184, 0.15);
        }
        .nav-link.primary {
            background: linear-gradient(135deg, #0ea5e9, #22c55e);
            color: #0f172a;
            font-weight: 600;
        }
        .nav-icon {
            width: 20px;
            text-align: center;
            font-size: 13px;
        }
        .sidebar-footer {
            margin-top: 24px;
            padding-top: 10px;
            border-top: 1px solid rgba(148, 163, 184, 0.2);
            font-size: 12px;
            color: #9ca3af;
        }
        .sidebar-footer a {
            color: #f97316;
            text-decoration: none;
        }
        .sidebar-footer a:hover {
            text-decoration: underline;
        }
        .content {
            display: flex;
            flex-direction: column;
            min-width: 0;
        }
        .topbar {
            display: flex;
            align-items: center;
            justify-content: space-between;
            padding: 14px 24px;
            border-bottom: 1px solid rgba(148, 163, 184, 0.25);
            background: rgba(15, 23, 42, 0.9);
            backdrop-filter: blur(10px);
            position: sticky;
            top: 0;
            z-index: 10;
        }
        .topbar-title {
            font-size: 16px;
            font-weight: 500;
            color: #e5e7eb;
        }
        .user-badge {
            display: flex;
            align-items: center;
            gap: 10px;
        }
        .user-name {
            font-size: 13px;
            color: #e5e7eb;
        }
        .logout-btn {
            padding: 6px 10px;
            border-radius: 999px;
            border: 1px solid rgba(248, 250, 252, 0.3);
            background: transparent;
            color: #f9fafb;
            font-size: 12px;
            text-decoration: none;
        }
        .logout-btn:hover {
            background: rgba(248, 250, 252, 0.08);
        }
        .main {
            padding: 20px 24px 24px;
        }
        .cards-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(230px, 1fr));
            gap: 16px;
            margin-bottom: 20px;
        }
        .stat-card {
            background: radial-gradient(circle at top left, rgba(56, 189, 248, 0.12), transparent 55%),
            radial-gradient(circle at bottom right, rgba(129, 140, 248, 0.18), transparent 55%),
            #020617;
            border-radius: 14px;
            padding: 14px 14px 16px;
            border: 1px solid rgba(148, 163, 184, 0.3);
        }
        .stat-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 6px;
        }
        .stat-title {
            font-size: 13px;
            color: #9ca3af;
        }
        .stat-value {
            font-size: 22px;
            font-weight: 600;
        }
        .stat-footer {
            font-size: 12px;
            color: #9ca3af;
            margin-top: 4px;
        }
        .quick-actions {
            background: #020617;
            border-radius: 14px;
            padding: 16px;
            border: 1px solid rgba(148, 163, 184, 0.3);
        }
        .section-title {
            font-size: 14px;
            font-weight: 500;
            margin-bottom: 10px;
        }
        .actions-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
            gap: 10px;
        }
        .action-card {
            border-radius: 10px;
            padding: 10px 12px;
            background: rgba(15, 23, 42, 0.9);
            border: 1px solid rgba(55, 65, 81, 0.8);
        }
        .action-title {
            font-size: 13px;
            font-weight: 500;
            margin-bottom: 4px;
        }
        .action-desc {
            font-size: 12px;
            color: #9ca3af;
            margin-bottom: 6px;
        }
        .action-link {
            font-size: 12px;
            color: #38bdf8;
            text-decoration: none;
        }
        .action-link:hover {
            text-decoration: underline;
        }
        @media (max-width: 900px) {
            .layout {
                grid-template-columns: 1fr;
            }
            .sidebar {
                display: none;
            }
        }
    </style>
</head>
<body>
<div class="layout">
    <aside class="sidebar">
        <div class="logo">
            <div class="logo-icon">GS</div>
            <div class="logo-text">GestionStock</div>
        </div>

        <div class="nav-section-title">Tableau de bord</div>
        <ul class="nav">
            <li class="nav-item">
                <a href="<%= request.getContextPath() %>/welcome" class="nav-link primary">
                    <span class="nav-icon">🏠</span>
                    <span>Vue d’ensemble</span>
                </a>
            </li>
        </ul>

        <div class="nav-section-title">Stock</div>
        <ul class="nav">
            <li class="nav-item">
                <a href="<%= request.getContextPath() %>/app/products" class="nav-link">
                    <span class="nav-icon">📦</span>
                    <span>Produits</span>
                </a>
            </li>
            <li class="nav-item">
                <a href="<%= request.getContextPath() %>/app/purchases" class="nav-link">
                    <span class="nav-icon">⬆️</span>
                    <span>Achats</span>
                </a>
            </li>
            <li class="nav-item">
                <a href="<%= request.getContextPath() %>/app/sales" class="nav-link">
                    <span class="nav-icon">⬇️</span>
                    <span>Ventes</span>
                </a>
            </li>
        </ul>

        <div class="sidebar-footer">
            Connecté en tant que
            <%
                Object user = session != null ? session.getAttribute("user") : null;
                if (user != null) {
                    out.print(user.toString());
                } else {
                    out.print("Utilisateur");
                }
            %>
        </div>
    </aside>

    <div class="content">
        <header class="topbar">
            <div class="topbar-title">Tableau de bord GestionStock</div>
            <div class="user-badge">
                <div class="user-name">
                    <%
                        Object user2 = session != null ? session.getAttribute("user") : null;
                        if (user2 != null) {
                            out.print(user2.toString());
                        } else {
                            out.print("Utilisateur");
                        }
                    %>
                </div>
                <a href="<%= request.getContextPath() %>/logout" class="logout-btn">Se déconnecter</a>
            </div>
        </header>

        <main class="main">
            <div class="cards-grid">
                <div class="stat-card">
                    <div class="stat-header">
                        <div class="stat-title">Produits</div>
                    </div>
                    <div class="stat-value">Vue & gestion</div>
                    <div class="stat-footer">Ajoutez, mettez à jour et consultez le stock de vos articles.</div>
                </div>
                <div class="stat-card">
                    <div class="stat-header">
                        <div class="stat-title">Achats</div>
                    </div>
                    <div class="stat-value">Entrées</div>
                    <div class="stat-footer">Enregistrez les approvisionnements pour suivre les entrées de stock.</div>
                </div>
                <div class="stat-card">
                    <div class="stat-header">
                        <div class="stat-title">Ventes</div>
                    </div>
                    <div class="stat-value">Sorties</div>
                    <div class="stat-footer">Suivez les ventes pour garder une vision claire des sorties.</div>
                </div>
            </div>

            <div class="quick-actions">
                <div class="section-title">Actions rapides</div>
                <div class="actions-grid">
                    <div class="action-card">
                        <div class="action-title">Gérer les produits</div>
                        <div class="action-desc">Créer un nouveau produit ou consulter la liste complète.</div>
                        <a href="<%= request.getContextPath() %>/app/products" class="action-link">Accéder aux produits →</a>
                    </div>
                    <div class="action-card">
                        <div class="action-title">Enregistrer un achat</div>
                        <div class="action-desc">Ajouter une entrée d’achat pour mettre à jour le stock.</div>
                        <a href="<%= request.getContextPath() %>/app/purchases" class="action-link">Accéder aux achats →</a>
                    </div>
                    <div class="action-card">
                        <div class="action-title">Enregistrer une vente</div>
                        <div class="action-desc">Déclarer une vente et décrémenter le stock automatiquement.</div>
                        <a href="<%= request.getContextPath() %>/app/sales" class="action-link">Accéder aux ventes →</a>
                    </div>
                </div>
            </div>
        </main>
    </div>
</div>
</body>
</html>

