//URL * EP
const API_URL_USUARIOS="http://localhost:8080/paseoapi/v1/usuarios"

// Función asíncrona para guardar
async function guardarUsuario(datos){
    let respuesta = await fetch(API_URL_USUARIOS,{ //A donde va 
        method:"POST", //Que método va a usar
        headers:{"Content-Type":"application/json"}, //Formato que llevan los datos
        body:JSON.stringify(datos) //Que voy a enviar
    })
    if(!respuesta.ok){
        let error = await respuesta.json()
        throw new Error(error.message)
    }
    return await respuesta.json()
}

// Función asíncrona para Eliminar
async function eliminarUsuario(id){
    let respuesta = await fetch(API_URL_USUARIOS+"/"+id,{
        method:"DELETE"
    })
    if(!respuesta.ok){
        let error=await respuesta.json()
        throw new Error(error.message)
    }
    return await respuesta.json()
}

//función asíncrona para Listar
async function listarUsuarios(){
    let respuesta = await fetch(API_URL_USUARIOS,{
        method:"GET"
    })
    if(!respuesta.ok){
        let error=await respuesta.json()
        throw new Error(error.message)
    }
    return await respuesta.json()
}

//Función asíncrona para Actualizar
async function modificarUsuario(id,datos){
    let respuesta = await fetch(API_URL_USUARIOS+"/"+id,{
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