<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Compra exitosa</title>

    <!-- AQUÍ ESTÁ EL CSS -->
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

    <header>
        <h1>📚 Librería BL</h1>
    </header>

    <div class="container">

        <div class="book" style="max-width:400px; margin:auto;">

            <h2>✅ ¡Compra realizada con éxito!</h2>

            <p><strong>📖 Libro:</strong> ${libro}</p>
            <p><strong>👤 Nombre:</strong> ${nombre}</p>

            <br>

            <a href="index.jsp">
                <button>Volver a la tienda</button>
            </a>

        </div>

    </div>

    <footer>
        <p>© 2026 Librería BL</p>
    </footer>

</body>
</html>
