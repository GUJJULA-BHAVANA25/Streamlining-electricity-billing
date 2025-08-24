function calculateBill() {
    const customerName = document.getElementById('customerName').value;
    const unitsConsumed = parseInt(document.getElementById('unitsConsumed').value);
    const ratePerUnit = parseFloat(document.getElementById('ratePerUnit').value);
    const customerType = document.getElementById('customerType').value;

    let totalBill = 0;
    let extraField = "";

    if (customerType === "commercial") {
        const discount = parseFloat(document.getElementById('commercialDiscount').value);
        totalBill = unitsConsumed * (ratePerUnit - discount);
    } else {
        const subsidyUnits = parseInt(document.getElementById('subsidyUnits').value);
        if (unitsConsumed <= subsidyUnits) {
            totalBill = 0;
        } else {
            totalBill = (unitsConsumed - subsidyUnits) * ratePerUnit;
        }
    }

    document.getElementById('billSummary').innerHTML = `
        <p>Customer Name: ${customerName}</p>
        <p>Units Consumed: ${unitsConsumed}</p>
        <p>Rate Per Unit: Rs.${ratePerUnit.toFixed(2)}</p>
        <p>Total Bill: Rs.${totalBill.toFixed(2)}</p>
    `;
}

document.getElementById('customerType').addEventListener('change', function () {
    const customerType = document.getElementById('customerType').value;
    const extraFields = document.getElementById('extraFields');

    if (customerType === 'commercial') {
        extraFields.innerHTML = `
            <label for="commercialDiscount">Commercial Rate Discount (Rs):</label><br>
            <input type="number" id="commercialDiscount" step="0.01" required><br><br>
        `;
    } else if (customerType === 'residential') {
        extraFields.innerHTML = `
            <label for="subsidyUnits">Subsidy Units:</label><br>
            <input type="number" id="subsidyUnits" required><br><br>
        `;
    }
});