function goBack() {
  window.history.back();
}

const quizNumber = 10;
let quizList = [];
let question = undefined;

async function init() {
  const selectedCategory = localStorage.getItem("selectedCategory");

  quizList = await adminApiProvider.getQuizList(selectedCategory);

  question = document.getElementById("question-content");

  question.textContent =
    quizList[quizNumber]?.content || "문제를 생성해주세요.";

  addAnswerAsChild(quizList[quizNumber]);
}

// document.addEventListener("click", handleClick);

window.onload = init;

function addAnswerAsChild(quiz) {
  const imgA = document.getElementById("imgA");

  if (imgA) {
    const imgElement = document.createElement("img");
    if (quiz.answer === "O") {
      imgElement.setAttribute("src", "/assets/img/ox/o.png");
      imgElement.setAttribute("alt", "o");
    } else {
      imgElement.setAttribute("src", "/assets/img/ox/x.png");
      imgElement.setAttribute("alt", "x");
    }

    imgA.appendChild(imgElement);
  }
}
