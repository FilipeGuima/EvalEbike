document.addEventListener("DOMContentLoaded", function () {
    $("#brand").change(function () {
        let brandId = $(this).val();
        console.log("Brand selected:", brandId); // Debugging

        $("#type").empty().append('<option disabled selected>Select Type</option>');

        if (brandId) {
            $.ajax({
                url: `/technician/types/${brandId}`,
                type: "GET",
                success: function (types) {
                    console.log("Types received:", types); // Debugging
                    types.forEach(function (type) {
                        $("#type").append(new Option(type, type));
                    });
                },
                error: function (xhr, status, error) {
                    console.error("Error loading types:", xhr.responseText);
                }
            });
        }
    });

    $(".select2").select2();
});
