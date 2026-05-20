const URL_BASE_V1 = "http://localhost:8080/api/v1"

export async function fetchApi(method = 'GET', ruta, body = null) {
    let url = `${URL_BASE_V1}${ruta}`;
    let respuesta = {};

    if (method === 'POST' || method === 'PUT') {
        respuesta = await fetch(url, {
            method: method,
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(body)
        });

    } else {
        respuesta = await fetch(url, {
            method: method
        });
    }

    return await respuesta.json();
}