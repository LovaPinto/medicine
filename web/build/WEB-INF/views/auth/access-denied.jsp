<%@ page contentType="text/html; charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>Accès refusé</title>
    </head>

    <body>
        <h1>Accès refusé</h1>
        <p>Votre rôle (<%= request.getAttribute("role") %>) ne permet pas d'accéder à cette page.</p>
        <p><a href="${pageContext.request.contextPath}/controller/profile">Retour au profil</a></p>
        <p><a href="${pageContext.request.contextPath}/controller/logout">Se déconnecter</a></p>
    </body>

    </html>
