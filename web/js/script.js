let libroActual = "";

function leer(titulo, contenido) {
    document.getElementById("modal").style.display = "flex";
    document.getElementById("tituloLibro").innerText = titulo;
    document.getElementById("contenidoLibro").innerText = contenido;
}

function cerrar() {
    document.getElementById("modal").style.display = "none";
}

function abrirCompra(libro) {
    libroActual = libro;
    document.getElementById("compraModal").style.display = "flex";
    document.getElementById("libroSeleccionado").innerText = "Libro: " + libro;

    document.getElementById("libroInput").value = libro;
}

function cerrarCompra() {
    document.getElementById("compraModal").style.display = "none";
}

  


