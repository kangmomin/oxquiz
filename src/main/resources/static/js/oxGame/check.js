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
  const selectedCategoryIndex = localStorage.getItem("selectedCategoryIndex");
  const selectedCategory = JSON.parse(
    localStorage.getItem("categories_oxgame")
  )[Number(selectedCategoryIndex) - 1].categoryName;
  if (!selectedCategory) {
    window.location.href = "/pages/oxGame/oxGameVer.html";
  }
  quizList = await adminApiProvider.getQuizList(selectedCategory);

  if (selectedCategoryIndex) {
    for (let i = 1; i < 6; i++) {
      let index = Number(
        localStorage.getItem(`category-${selectedCategoryIndex}-input-${i}`)
      );
      try {
        addAnswerAsChild(quizList[index - 1]);
      } catch {
        console.log("없습니다.");
      }
    }
  } else {
    quizList.forEach((quiz) => {
      addAnswerAsChild(quiz);
    });
  }
  addButtons();
}

document.addEventListener("click", handleClick);

window.onload = init;

function addAnswerAsChild(quiz) {
  const parentElement = document.querySelector(".answerLeft");

  if (parentElement) {
    const divElement = document.createElement("div");

    const pElement = document.createElement("p");
    pElement.textContent = quiz.content;

    const imgElement = document.createElement("img");
    if (quiz.answer === "O") {
      imgElement.setAttribute("src", "/assets/img/ox/o.png");
      imgElement.setAttribute("alt", "o");
    } else {
      imgElement.setAttribute("src", "/assets/img/ox/x.png");
      imgElement.setAttribute("alt", "x");
    }

    divElement.appendChild(pElement);
    divElement.appendChild(imgElement);

    parentElement.appendChild(divElement);
  }
}

function addButtons() {
  const parentElement = document.querySelector(".answerLeft");

  const divElement = document.createElement("div");
  divElement.setAttribute("class", "answerRight");

  const aElement1 = document.createElement("a");
  //   aElement1.setAttribute("href", "/pages/oxGame/oxGameVer.html");
  aElement1.onclick = Restart;
  const pElement1 = document.createElement("p");
  pElement1.textContent = "다시하기";
  aElement1.appendChild(pElement1);

  const aElement2 = document.createElement("a");
  //   aElement2.setAttribute("href", "./oxGame.html");
  aElement2.onclick = GoHome;
  //   aElement2.setAttribute("href", "/pages/oxGame/oxGame.html");
  const pElement2 = document.createElement("p");
  pElement2.textContent = "홈으로";
  aElement2.appendChild(pElement2);

  divElement.appendChild(aElement1);
  divElement.appendChild(aElement2);

  parentElement.appendChild(divElement);
}

function Restart() {
  window.location.href = "/pages/oxGame/oxGameVer.html";
}

function GoHome() {
  window.location.href = "/pages/oxGame/oxGame.html";
}
