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
                const response = await fetch(`/api/test/${testId}/comments`, {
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
