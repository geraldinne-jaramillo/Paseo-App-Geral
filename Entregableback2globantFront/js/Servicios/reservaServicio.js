const API_URL_RESERVAS="http://localhost:8080/paseoapi/v1/reservas"

async function guardarReserva(datos) {
    let respuesta = await fetch(API_URL_RESERVAS, { //Aquí empieza la petición
        method:"POST",
        headers: {"content-Type":"application/json"},
        body:JSON.stringify(datos)
    }) 
    if(!respuesta.ok) {
        let error = await respuesta.json
        throw new Error(error.message)
    }
    return await respuesta.json()
}


async function listarReservas () {
    let respuesta = await fetch(API_URL_RESERVAS, {
        method:"GET",
    })
    if (!respuesta.ok) {
        let error = await respuesta.json()
        throw new Error(error.message)
    }
    return await respuesta.json()
}


async function modificarReserva (id,datos) {
    let respuesta = await fetch(API_URL_RESERVAS+"/"+id, {
         method:"PUT",
        headers:{"Content-Type":"application/json"},
        body:JSON.stringify(datos)
    })
    if(!respuesta.ok){
        let error = await respuesta.json()
        throw new Error(error.message)
    }
    return await respuesta.json()
}


async function eliminarReserva (id) {
     let respuesta = await fetch(API_URL_RESERVAS+"/"+id,{
        method:"DELETE"
    })
    if(!respuesta.ok){
        let error=await respuesta.json()
        throw new Error(error.message)
    }
        return await respuesta.json()
}