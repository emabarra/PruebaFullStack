const botonCargar = document.getElementById("btnCargar");
const mensaje = document.getElementById("mensaje");
const tabla = document.getElementById("tablaPacientes");

botonCargar.addEventListener("click", cargarPacientes);

async function cargarPacientes() {
    mensaje.textContent = "Cargando pacientes...";
    tabla.innerHTML = '<tr><td colspan="6" class="sin-datos">Consultando datos...</td></tr>';

    try {
        const respuesta = await fetch("/api/v1/pacientes");

        if (respuesta.status === 204) {
            mensaje.textContent = "No hay pacientes registrados en la base de datos.";
            tabla.innerHTML = '<tr><td colspan="6" class="sin-datos">No se encontraron pacientes.</td></tr>';
            return;
        }

        if (!respuesta.ok) {
            throw new Error("Error al consultar el endpoint. Código: " + respuesta.status);
        }

        const pacientes = await respuesta.json();

        if (!pacientes || pacientes.length === 0) {
            mensaje.textContent = "No hay pacientes registrados en la base de datos.";
            tabla.innerHTML = '<tr><td colspan="6" class="sin-datos">No se encontraron pacientes.</td></tr>';
            return;
        }

        mensaje.textContent = "Pacientes cargados correctamente: " + pacientes.length;
        tabla.innerHTML = "";

        for (let i = 0; i < pacientes.length; i++) {
            const paciente = pacientes[i];
            const fila = document.createElement("tr");

            fila.innerHTML = `
                <td>${paciente.id ?? ""}</td>
                <td>${paciente.run ?? ""}</td>
                <td>${paciente.nombre ?? ""}</td>
                <td>${paciente.apellido ?? ""}</td>
                <td>${formatearFecha(paciente.fechaNacimiento)}</td>
                <td>${paciente.correo ?? ""}</td>
            `;

            tabla.appendChild(fila);
        }
    } catch (error) {
        mensaje.textContent = "Ocurrió un problema al cargar los pacientes.";
        tabla.innerHTML = '<tr><td colspan="6" class="sin-datos">No fue posible conectar con el servidor.</td></tr>';
        console.error(error);
    }
}

function formatearFecha(fecha) {
    if (!fecha) {
        return "";
    }

    const fechaObjeto = new Date(fecha);

    if (isNaN(fechaObjeto.getTime())) {
        return fecha;
    }

    return fechaObjeto.toLocaleDateString("es-CL");
}
