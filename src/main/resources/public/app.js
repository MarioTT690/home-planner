async function refreshScreen() {
    const response = await fetch("/budget")
    const total = await response.json()
    document.getElementById("budget").textContent = "Budget: " + total + "$"

    const response2 = await fetch("/components")
    const components = await response2.json()
    const container = document.getElementById("devices")
    container.innerHTML = ""
    components.forEach(element => {

        /*container.innerHTML += "<p>" + element.name + "</p>",*/
        const deviceElement = document.createElement("div");
        deviceElement.className = "device-card";
        deviceElement.textContent = element.name;
        deviceElement.style.left = element.x + "px";
        deviceElement.style.top = element.y + "px";
        deviceElement.dataset.id = element.id;
        container.appendChild(deviceElement);

        deviceElement.addEventListener("pointerdown", e => {
            const rectangle = deviceElement.getBoundingClientRect();
            draggingCard = deviceElement;
            offsetX = e.clientX - rectangle.left;
            offsetY = e.clientY - rectangle.top;
            e.preventDefault();
        });
    });
}

let draggingCard = null;
let offsetX = 0;
let offsetY = 0;

refreshScreen()

document.getElementById("components-form").addEventListener("submit", async (e) => {
    e.preventDefault();

    const newComponent = {
        name: document.getElementById("name").value,
        brand: document.getElementById("brand").value,
        model: document.getElementById("model").value,
        category: document.getElementById("category").value,
        status: document.getElementById("status").value,
        price: (document.getElementById("price").value == "") ? null : parseFloat(document.getElementById("price").value)
    }
    await fetch("/components", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(newComponent)
    });

    await refreshScreen()
    document.getElementById("components-form").reset()

});

document.addEventListener("pointermove", e => {
    if (draggingCard === null) {
        return;
    }
    const boardRect = document.getElementById("devices").getBoundingClientRect();
    const newX = e.clientX - offsetX - boardRect.left;
    const newY = e.clientY - offsetY - boardRect.top;
    draggingCard.style.left = newX + "px";
    draggingCard.style.top = newY + "px";

});

document.addEventListener("pointerup", async (e) => {
    if (draggingCard === null) {
        return;
    }
    const id = draggingCard.dataset.id;
    const x_coordinate_persistance = parseInt(draggingCard.style.left);
    const y_coordinate_persistance = parseInt(draggingCard.style.top);

    draggingCard = null;
    await fetch("/components/" + id, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ x: x_coordinate_persistance, y: y_coordinate_persistance })
    });
});