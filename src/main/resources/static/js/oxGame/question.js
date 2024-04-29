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

async function init() {
  const selectedCategory = localStorage.getItem("selectedCategory");
  const quizPage = parseInt(localStorage.getItem("quizPage")) || 0;
  if (!selectedCategory) {
    window.location.href = "/pages/oxGame/oxGameVer.html";
  }
  quizList = await adminApiProvider.getQuizList(selectedCategory);
  console.log(quizList);

  question = document.getElementById("question-content");
  question.textContent = quizList[quizPage].content;
}

document.addEventListener("click", handleClick);

window.onload = init;

function checkTrue(answer) {
  const quizPage = parseInt(localStorage.getItem("quizPage")) || 0;
  let result = localStorage.getItem("quizAnswer") || "";
  if (answer === "O") {
    result += "1";
  } else {
    result += "0";
  }
  localStorage.setItem("quizAnswer", result);
  localStorage.setItem("quizPage", quizPage + 1);
  question.textContent = quizList[quizPage].content;
  if (result.length === quizList.length) {
    window.location.href = "/pages/oxGame/oxGameEnd.html";
  } else {
    window.location.reload();
  }
}

function checkFalse(answer) {
  let result = localStorage.getItem("quizAnswer") || "";
  if (!answer === "X") {
    result += "1";
  } else {
    result += "0";
  }
  localStorage.setItem("quizAnswer", result);
  localStorage.setItem("quizPage", quizPage + 1);
  question.textContent = quizList[quizPage].content;
  if (result.length === quizList.length) {
    window.location.href = "/pages/oxGame/oxGameEnd.html";
  } else {
    window.location.reload();
  }
}
