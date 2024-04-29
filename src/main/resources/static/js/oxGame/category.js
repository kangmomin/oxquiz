document.addEventListener("DOMContentLoaded", function () {
  const categorySelects = document.querySelectorAll(".categorySelect");

  function handleCategorySelect(index) {
    const sound = new Audio("/assets/sound/click.mp3");
    sound.play();

    setTimeout(() => {
      window.location.href = "oxStartPage.html";
    }, 700);

    setSelectedCategoryIndex(index);
  }

  categorySelects.forEach(function (categorySelect, index) {
    categorySelect.addEventListener("click", function () {
      handleCategorySelect(index + 1);
    });
  });

  const categoryIdx = localStorage.getItem("selectedCategoryIndex");
  const selectedCategory =
      JSON.parse(
          localStorage.getItem( "categories_oxgame")
      )[Number(categoryIdx) - 1].categoryName

  const changeText = document.querySelector(".changeText");

  changeText.innerHTML = `<span></span>${selectedCategory}<span></span>`;
});

function goBack() {
  window.history.back();
}

window.onload = async () => {
  const categories = await adminApiProvider.getQuizCategoryList();
  const categoryNames = document.querySelectorAll(".categoryName");
  localStorage.setItem("categories_oxgame", JSON.stringify(categories))

  // Assuming the order of categories fetched matches the order in the HTML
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
