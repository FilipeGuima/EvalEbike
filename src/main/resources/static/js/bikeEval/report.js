import { header, token } from '../util/csrf.js';

document.addEventListener('DOMContentLoaded', function () {
    const editBtn = document.getElementById('editBtn');
    const textarea = document.getElementById('commentText');
    const testId = document.getElementById('testId').value;

    editBtn.addEventListener('click', async function () {
        if (textarea.disabled) {
            textarea.disabled = false;
            editBtn.textContent = 'Save';
            textarea.focus();
        } else {
            const commentValue = textarea.value.trim();

            if (commentValue === "") {
                alert("Comments must not be empty.");
                return;
            }

            try {
                const response = await fetch(`/api/tests/${testId}/comments`, {
                    method: 'PATCH',
                    headers: {
                        'Content-Type': 'application/json',
                        [header]: token
                    },
                    body: JSON.stringify(commentValue)
                });

                if (!response.ok) {
                    throw new Error("Failed to save comment");
                }

                // Success: reset UI
                textarea.disabled = true;
                editBtn.textContent = 'Edit';
                // Optionally show a success message
                console.log("Comment updated successfully");
            } catch (error) {
                console.error("Error saving comment:", error);
                alert("An error occurred while saving the comment.");
            }
        }
    });
});

document.addEventListener("DOMContentLoaded", function () {
    const button = document.getElementById("downloadPdfBtn");

    button?.addEventListener("click", () => {
        // Select the entire container you want to export
        const reportContent = document.querySelector(".container");

        const opt = {
            margin:       0.5,
            filename:     'bike-evaluation-report.pdf',
            image:        { type: 'jpeg', quality: 0.98 },
            html2canvas:  { scale: 2 },
            jsPDF:        { unit: 'in', format: 'a4', orientation: 'portrait' }
        };

        // Convert and save
        html2pdf().set(opt).from(reportContent).save();
    });
});
