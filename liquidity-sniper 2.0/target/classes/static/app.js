document.addEventListener("DOMContentLoaded", () => {
    const solBtn = document.getElementById("test-solana");
    const ethBtn = document.getElementById("test-ethereum");
    const ethOutput = document.getElementById("ethData");
    const solOutput = document.getElementById("solanaData");

    async function callEthApi() {
        const res = await fetch("/api/test-ethereum", { method: "POST" });
        const text = await res.text();
        ethOutput.innerHTML = `<p>${text}</p>`;
    }

    async function callSolApi() {
        const res = await fetch("/api/test-solana", { method: "POST" });
        const text = await res.text();
        solOutput.innerHTML = `<p>${text}</p>`;
    }

    solBtn.addEventListener("click", callSolApi);
    ethBtn.addEventListener("click", callEthApi);
});


function showAlert() {
    alert("Test Alert: It works!");
}

function executeTrade() {
    fetch("/api/trade/execute", { method: "POST" })
        .then(res => res.json())
        .then(data => {
            document.getElementById("tradeResult").innerText = JSON.stringify(data, null, 2);
        })
        .catch(err => console.error(err));
}
