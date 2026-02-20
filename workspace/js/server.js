document.addEventListener("DOMContentLoaded", function () {
    const dropdown = document.getElementById("dropdown");
    const items = dropdown.querySelectorAll("li");
    let selectedIndex = -1;

    // Function to highlight the selected item
    function highlightSelected(index) {
        items.forEach((item, i) => {
            item.classList.remove("selected");
            if (i === index) {
                item.classList.add("selected");
            }
        });
    }
    document.querySelector('ul').addEventListener('keypress', function (event) {
        alert('Key pressed in the list!');
    });
    // Handle keydown events
    dropdown.addEventListener("keydown", function (event) {
        if (event.key === "ArrowDown") {
            // Move to the next item
            selectedIndex = (selectedIndex + 1) % items.length;
            highlightSelected(selectedIndex);
            event.preventDefault(); // Prevent default scrolling behavior
        } else if (event.key === "ArrowUp") {
            // Move to the previous item
            selectedIndex = (selectedIndex - 1 + items.length) % items.length;
            highlightSelected(selectedIndex);
            event.preventDefault(); // Prevent default scrolling behavior
        } else if (event.key === "Enter" && selectedIndex >= 0) {
            // Handle selection on Enter key
            alert(`You selected: ${items[selectedIndex].textContent}`);
        }
    });
});

 // Get the elements
 const customSelect = document.querySelector('.custom-select');
 const selectedOption = customSelect.querySelector('.selected-option');
 const optionsList = customSelect.querySelector('.select-options');
 const options = customSelect.querySelectorAll('.select-option');
 let selectedIndex = -1;
 
 // Toggle the dropdown when the custom select is clicked
 customSelect.addEventListener('click', () => {
     customSelect.classList.toggle('open');
 });

 // Update selected option and close dropdown when an option is selected
 options.forEach(option => {
     option.addEventListener('click', () => {
         selectedOption.textContent = option.textContent;  // Update the displayed selected option
         customSelect.classList.remove('open');            // Close the dropdown
         // Optionally, you can use the data-value attribute if you need to retrieve the selected value
         console.log('Selected value:', option.getAttribute('data-value'));
     });
 });

 // Close the dropdown if the user clicks outside of it
 document.addEventListener('click', (event) => {
     if (!customSelect.contains(event.target)) {
         customSelect.classList.remove('open');
     }
 });

 customSelect.addEventListener('keydown', (event) => {
     if (event.key === 'ArrowDown') {
         selectedIndex = Math.min(options.length - 1, selectedIndex + 1);
     } else if (event.key === 'ArrowUp') {
         selectedIndex = Math.max(0, selectedIndex - 1);
     } else if (event.key === 'Enter' && selectedIndex >= 0) {
         options[selectedIndex].click();
     }

     // Highlight the current option
     options.forEach((option, index) => {
         option.style.backgroundColor = (index === selectedIndex) ? '#f1f1f1' : '';
     });
 });

