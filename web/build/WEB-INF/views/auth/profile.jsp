<%@ page contentType="text/html; charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>Profil</title>
    </head>

    <body>
        <h1>Profil</h1>
        <p>Cette méthode est annotée <code>@Auth(roles = { "ADMIN", "USER" })</code>.</p>
        <p>Utilisateur : <%= request.getAttribute("user") %></p>
        <p>Rôle : <%= request.getAttribute("role") %></p>
        <p><a href="${pageContext.request.contextPath}/controller/logout">Se déconnecter</a></p>
    </body>

    </html>
