document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll(".dropdown-item").forEach(item => {
        item.addEventListener("click", function (e) {
            e.preventDefault();
            const selectedParam = this.getAttribute("data-param");
            const selectedText = this.textContent;

            document.getElementById("search_param").value = selectedParam;
            document.getElementById("search_concept").textContent = selectedText;
        });
    });
});


