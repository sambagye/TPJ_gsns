<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>GestionStock - Connexion</title>
    <style>
        * { box-sizing: border-box; }
        body {
            margin: 0;
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
            background-color: #f0f2f5;
        }
        .page {
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
        }
        .layout {
            display: flex;
            max-width: 980px;
            width: 100%;
            align-items: center;
            justify-content: space-between;
        }
        .brand {
            max-width: 500px;
        }
        .brand-title {
            color: #1877f2;
            font-size: 56px;
            font-weight: 700;
            margin: 0 0 10px;
            font-family: system-ui, -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif;
        }
        .brand-subtitle {
            font-size: 20px;
            line-height: 1.4;
            color: #1c1e21;
        }
        .login-card {
            width: 100%;
            max-width: 396px;
            background: #fff;
            border-radius: 8px;
            box-shadow: 0 2px 12px rgba(0,0,0,0.15);
            padding: 16px;
        }
        .login-inner {
            padding: 8px 0 0;
        }
        .form-group {
            margin-bottom: 12px;
        }
        input[type="text"],
        input[type="password"] {
            width: 100%;
            padding: 14px 16px;
            border-radius: 6px;
            border: 1px solid #dddfe2;
            font-size: 14px;
            outline: none;
        }
        input[type="text"]:focus,
        input[type="password"]:focus {
            border-color: #1877f2;
            box-shadow: 0 0 0 2px rgba(24, 119, 242, 0.2);
        }
        .btn-login {
            width: 100%;
            padding: 12px 16px;
            border-radius: 6px;
            border: none;
            background-color: #1877f2;
            color: #fff;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
        }
        .btn-login:hover {
            background-color: #166fe5;
        }
        .divider {
            border-top: 1px solid #dadde1;
            margin: 16px 0;
        }
        .error {
            background: #fef2f2;
            border: 1px solid #fecaca;
            color: #b91c1c;
            font-size: 13px;
            padding: 8px 10px;
            border-radius: 6px;
            margin-bottom: 12px;
        }
        .hint {
            margin-top: 10px;
            font-size: 12px;
            color: #65676b;
            text-align: center;
        }
        .hint code {
            background: #f0f2f5;
            padding: 2px 6px;
            border-radius: 4px;
            font-size: 11px;
        }
        @media (max-width: 900px) {
            .layout {
                flex-direction: column;
                align-items: center;
            }
            .brand {
                text-align: center;
                margin-bottom: 24px;
            }
            .brand-title {
                font-size: 48px;
            }
            .brand-subtitle {
                font-size: 18px;
            }
        }
    </style>
</head>
<body>
<div class="page">
    <div class="layout">
        <div class="brand">
            <h1 class="brand-title">GestionStock</h1>
            <div class="brand-subtitle">
                GestionStock vous aide à suivre vos produits, vos achats et vos ventes pour une gestion de stock simple et efficace.
            </div>
        </div>

        <div class="login-card">
            <div class="login-inner">
                <%
                    String error = (String) request.getAttribute("error");
                    if (error != null) {
                %>
                <div class="error"><%= error %></div>
                <%
                    }
                %>

                <form method="post" action="<%= request.getContextPath() %>/login">
                    <div class="form-group">
                        <input type="text" id="username" name="username" placeholder="Adresse e-mail ou téléphone" autocomplete="off" required/>
                    </div>
                    <div class="form-group">
                        <input type="password" id="password" name="password" placeholder="Mot de passe" required/>
                    </div>
                    <button type="submit" class="btn-login">Se connecter</button>
                </form>

                <div class="divider"></div>
                <div class="hint">
                    Pour les tests : <code>admin / admin123</code>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
