document.addEventListener("DOMContentLoaded", function () {
  const categoryNames = document.querySelectorAll(".categoryName");

  function handleCategoryClick(event) {
    const selectedCategory = event.target.textContent.trim();
    const sound = new Audio("/assets/sound/click.mp3");
    sound.play();

    localStorage.setItem("selectedCategory", selectedCategory);

    setTimeout(() => {
      window.location.href = "boardStartPage.html";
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

document.addEventListener("DOMContentLoaded", function () {
  const categoryNames2 = document.querySelectorAll(".categoryName2");

  function handleCategoryClick(event) {
    const selectedCategory2 = event.target.textContent.trim();
    const sound = new Audio("/assets/sound/click.mp3");
    sound.play();

    localStorage.setItem("selectedCategory2", selectedCategory2);

    setTimeout(() => {
      window.location.href = "boardEducationStart.html";
    }, 700);
  }

  categoryNames2.forEach(function (category) {
    category.addEventListener("click", handleCategoryClick);
  });
});

document.addEventListener("DOMContentLoaded", function () {
  const selectedCategory2 = localStorage.getItem("selectedCategory2");

  const changeText = document.querySelector(".changeText2");

  changeText.innerHTML = `<span></span>${selectedCategory2}<span></span>`;
});

function goBack() {
  window.history.back();
}

window.onload = async () => {
  const categories = await adminApiProvider.getBoardCategoryList();
  const categoryNames = document.querySelectorAll(".categoryName");

  categories.forEach((category, index) => {
    console.log("category", category, index);
    if (categoryNames[index]) {
      categoryNames[index].textContent = category.categoryName;
    }
  });

  const categories2 = await adminApiProvider.getBoardCategoryList();
  const categoryNames2 = document.querySelectorAll(".categoryName2");

  categories2.forEach((category, index) => {
    console.log("category", category, index);
    if (categoryNames2[index]) {
      categoryNames2[index].textContent = category.categoryName;
    }
  });
};
