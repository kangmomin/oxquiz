function goBack() {
  window.history.back();
}

function handleClick(event) {
  event.preventDefault();
  var link = event.target.closest("a");
  if (!link) return;

  var selectBtn = link.closest(".selectBtn");
  if (!selectBtn) return;

  selectBtn.classList.add("clicked");
  setTimeout(function () {
    selectBtn.classList.remove("clicked");
    setTimeout(function () {
      window.location.href = link.href;
    }, 300);
  }, 300);
}

let quizList = [];
let question = undefined;

let quizIndex = 2;
let answerKey = `oxGameAnswer${quizIndex}`;

async function init() {
  const categoryIdx = localStorage.getItem("selectedCategoryIndex");
  const selectedCategory = JSON.parse(
    localStorage.getItem("categories_oxgame")
  )[Number(categoryIdx) - 1].categoryName;

  quizIndex = Number(
    localStorage.getItem("category-" + categoryIdx + "-input-2")
  );
  answerKey = `oxGameAnswer${quizIndex}`;

  if (!selectedCategory) {
    window.location.href = "/pages/oxGame/oxGameVer.html";
  }
  quizList = await adminApiProvider.getQuizList(selectedCategory);
  question = document.getElementById("question-content");

  question.textContent =
    quizList[quizIndex - 1]?.content || "문제를 생성해주세요.";
}

document.addEventListener("click", handleClick);

window.onload = init;

function checkTrue() {
  localStorage.setItem(answerKey, "O");
  window.location.href = `/pages/oxGame/oxGameQuestion3.html`;
}

function checkFalse() {
  localStorage.setItem(answerKey, "X");
  window.location.href = `/pages/oxGame/oxGameQuestion3.html`;
}
