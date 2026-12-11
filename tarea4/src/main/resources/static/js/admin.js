const botones = document.querySelectorAll(".mostrarFormulario");

botones.forEach(function(boton) {

    const articulo = boton.closest("article");

    const formulario = articulo.querySelector(".formularioEliminacion");
    const motivo = formulario.querySelector(".motivo");
    const mensajeError = formulario.querySelector(".mensajeError");

    // Mostrar formulario
    boton.addEventListener("click", function() {
        formulario.hidden = false;
    });

    // Validar formulario
    formulario.addEventListener("submit", function(event) {

        const largo = motivo.value.trim().length;

        if (largo <= 5 || largo >= 200) {
            event.preventDefault();
            mensajeError.hidden = false;
        } else {
            mensajeError.hidden = true;
        }

    });

});