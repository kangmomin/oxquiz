document.addEventListener("DOMContentLoaded", function () {
  const categoryNames = document.querySelectorAll(".categoryName");

  function handleCategoryClick(event) {
    const selectedCategory = event.target.textContent.trim();
    const sound = new Audio("/assets/sound/click.mp3");
    sound.play();

    localStorage.setItem("selectedCategory", selectedCategory);

    setTimeout(() => {
      window.location.href = "oxEducationStart.html";
    }, 700);
  }

  categoryNames.forEach(function (category) {
    category.addEventListener("click", handleCategoryClick);
  });
});

document.addEventListener("DOMContentLoaded", function () {
  const selectedCategory = localStorage.getItem("selectedCategory");

  const changeText = document.querySelector(".changeText");

  changeText.innerHTML = `<span></span>${selectedCategory}<span></span>`;
});

function goBack() {
  window.history.back();
}

window.onload = async () => {
  const categories = await adminApiProvider.getQuizCategoryList();
  const categoryNames = document.querySelectorAll(".categoryName");

  categories.forEach((category, index) => {
    console.log("category", category, index);
    if (categoryNames[index]) {
      categoryNames[index].textContent = category.categoryName;
    }
  });
};

function setSelectedCategoryIndex(index) {
  localStorage.setItem("selectedCategoryIndex", index);
}
