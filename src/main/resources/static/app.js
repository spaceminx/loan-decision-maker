document.getElementById("loanForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const personalCode = document.getElementById("personalCode").value;
    const loanAmount = parseInt(document.getElementById("loanAmount").value);
    const loanPeriod = parseInt(document.getElementById("loanPeriod").value);

    const requestBody = {
        personalCode,
        loanAmount,
        loanPeriod
    };

    try {
        const response = await fetch("http://localhost:8080/api/decision", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(requestBody)
        });

        const data = await response.json();

        document.getElementById("result").innerText =
            `Decision: ${data.decision}, Amount: ${data.amount} €`;

    } catch (error) {
        document.getElementById("result").innerText = "Error calling API";
    }
});