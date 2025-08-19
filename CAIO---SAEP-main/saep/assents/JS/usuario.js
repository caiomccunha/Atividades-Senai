//get usuarios
fetch (`http://localhost:8080/empresa/usuario`, {
    method : 'GET',
    headers: {
        'Content-Type': 'application.json'
    },
    body: JSON.stringify()
})
.then(res => res.json())
.then(data=>{
    console.log("Resposta: ", data);
})

function addLinha (dadosAPI){
    const tabela = document.getElementById('tabelaUsuarios');
    dadosAPI.forEach(element => {
        const linha = document.createElement();

        linha.innerHTML(`
        <tr>
            <td class= "px-4 py-2">${element.id}</td>
            <td class= "px-4 py-2">${element.nome}</td>
            <td class= "px-4 py-2">${element.email}</td>
            <td class= "px-4 py-2"><button onclick="remover(this,${element.id})">remover
            button onclick= "editar(this, event, ${element.id}</button></td>
        <tr>`);

        tabela.appendChild(linha);
});

function adicionar(event){
    event.preventDefaut();

    const nome = document.getElementById('nome').value;
    const email = document.getElementById('email').value;

    if(nome && email){
        this.addLinha([{"nome" : nome.trim(), "email" : email.trim()}]);

        document.getElementById('nome').value = '';
        document.getElementById('email').value = '';

    fetch (`http://localhost:8080/empresa/usuario`, {
        method: 'POST',
        headers: {
            'Content-Type' : 'application.json'
        },
        body: JSON.stringify({"nome" : nome, "email" : email})
    })
    .then(res => res.json())
    .then(data => {
        console.log ("Erro na API: ", data);
    })
    .catch(erro =>{
        console.log(erro)
    })
    }

    
}


    
}