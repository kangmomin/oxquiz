function goBack() {
  window.history.back();
}

function goCheck() {
  window.location.href = "/pages/oxGame/oxGameCheck.html";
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

const answerKey = "oxGameAnswer1";
const quizIndex = 0;

async function init() {
  const selectedCategoryIndex = localStorage.getItem("selectedCategoryIndex");
  const selectedCategory = JSON.parse(
    localStorage.getItem("categories_oxgame")
  )[Number(selectedCategoryIndex) - 1].categoryName;

  if (!selectedCategory) {
    window.location.href = "/pages/oxGame/oxGameVer.html";
  }
  quizList = await adminApiProvider.getQuizList(selectedCategory);
  let answerCount = 0;

  for (let i = 0; i < 5; i++) {
    const quizNumber = `category-${selectedCategoryIndex}-input-${i + 1}`;
    console.log(quizNumber);
    const quizKey = localStorage.getItem(quizNumber) || i + 1;
    console.log(quizKey);
    //const answerKey = "oxGameAnswer" + (i + 1);
    const answerKey = "oxGameAnswer" + quizKey;
    const userAnswer = localStorage.getItem(answerKey);
    console.log(userAnswer);
    console.log(quizList[quizKey - 1]);
    if (quizList[quizKey - 1] && userAnswer === quizList[quizKey - 1].answer) {
      answerCount++;
    }
  }

  console.log("answerCount", answerCount);

  // quizList.forEach((quiz, i) => {
  //   const answerKey = "oxGameAnswer" + (i + 1);
  //   const userAnswer = localStorage.getItem(answerKey);
  //   if (userAnswer === quiz.answer) {
  //     answerCount++;
  //   }
  // });
  localStorage.setItem("oxGameAnswerCount", answerCount);

  const answerCountBoard = document.getElementById("answerCountBoard");
  const img = document.createElement("img");
  img.src = `/assets/img/ox/blackboard${answerCount}.png`;
  img.alt = answerCount;
  answerCountBoard.appendChild(img);
}

document.addEventListener("click", handleClick);

window.onload = init;
