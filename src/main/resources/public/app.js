async function refreshScreen(){
    const response=await fetch("/budget")
    const total=await response.json()
    document.getElementById("budget").textContent="Budget: "+total+"$"
    
    const response2=await fetch("/components")
    const components=await response2.json()
    const container = document.getElementById("devices")
    container.innerHTML=""
    components.forEach(element => {
        
        container.innerHTML+="<p>"+element.name+"</p>"
    });
}

refreshScreen()

document.getElementById("components-form").addEventListener("submit", async(e) =>{e.preventDefault();

const newComponent={
    name:document.getElementById("name").value,
    brand:document.getElementById("brand").value,
    model:document.getElementById("model").value,
    category:document.getElementById("category").value,
    status:document.getElementById("status").value,
    price:(document.getElementById("price").value=="")? null:parseFloat(document.getElementById("price").value)
}
await fetch("/components", {method:"POST", headers:{"Content-Type":"application/json"}, body:JSON.stringify(newComponent)

});

await refreshScreen()
document.getElementById("components-form").reset()

});