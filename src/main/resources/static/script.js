const API = "http://localhost:8080/products";

document.addEventListener("DOMContentLoaded", loadProducts);

document.getElementById("productForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const product = {
        name: name.value,
        category: category.value,
        totalStock: totalStock.value,
        availableStock: availableStock.value
    };

    fetch(API, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(product)
    }).then(() => {
        this.reset();
        loadProducts();
    });
});

function loadProducts() {
    fetch(API)
        .then(res => res.json())
        .then(data => {
            const table = document.getElementById("productTable");
            table.innerHTML = "";

            data.forEach(p => {
                table.innerHTML += `
                    <tr>
                        <td>${p.id}</td>
                        <td>${p.name}</td>
                        <td>${p.category}</td>
                        <td>${p.totalStock}</td>
                        <td>${p.availableStock}</td>
                        <td>
                            <button class="btn btn-sm btn-warning"
                                onclick="reduceStock(${p.id})">
                                Reduce 1
                            </button>
                        </td>
                    </tr>`;
            });
        });
}

function reduceStock(id) {
    fetch(`${API}/${id}/reduce?qty=1`, { method: "POST" })
        .then(() => loadProducts());
}
