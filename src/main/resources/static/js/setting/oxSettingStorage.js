window.onload = async () => {
  const categories = await adminApiProvider.getQuizCategoryList();

  let categoryElements = document.getElementsByClassName("category");
  let categoryIdElements = document.getElementsByClassName("categoryId");

  categories.forEach((category, i) => {
    // // 게임용 리스트 > 카테고리 이름 반영
    // const labelId = `category-${index + 1}-label`;
    // const label = document.getElementById(labelId);

    // label.textContent = category?.categoryName;

    console.log(i, category);
    categoryElements.item(i + 1).value = category?.categoryName ?? "";
    categoryIdElements.item(i).value = category?.categoryId ?? "";
    //질문 리스트 탭 이름 반영
    const tabLinks = document.getElementsByClassName("tablink");
    if (tabLinks.length > i) {
      tabLinks[i].textContent = category?.categoryName ?? "";
      tabLinks[i].setAttribute("data-category-id", category?.categoryId ?? "");
      tabLinks[i].addEventListener("click", () => {});
      tabLinks[i].setAttribute(
        "onclick",
        "openTab(event, '" + categoryIdElements.item(i).value + "_content')"
      );
    }
  });
  //질문추가 셀렉 리스트 반영
  const selectElement = document.getElementById("categorySelect");
  categories.forEach((category) => {
    const option = document.createElement("option");
    option.value = category.categoryId;
    option.textContent = category.categoryName;
    selectElement.appendChild(option);
  });

  fetchQuestionsByCategory();
};

async function saveToLocalStorage() {
  const category = document.getElementsByClassName("category");
  const categoryIds = document.getElementsByClassName("categoryId");
  const categories = [];

  for (let i = 0; i < 4; i++) {
    let categoryName = category[i + 1].value;
    let categoryId = categoryIds[i].value;

    categories.push({
      categoryName: categoryName === "" ? null : categoryName,
      categoryId: categoryId === "" ? null : categoryId,
      categoryType: "OXQUIZ",
    });
  }

  let response = await adminApiProvider.saveCategoryList(categories);

  alert(response.message);

  window.location.reload();
}

// 질문 저장
async function saveQuestion() {
  const category = document.getElementById("categorySelect").value;
  const question = document.getElementById("question").value;
  const answer = document.getElementById("answer").value;

  let response = await adminApiProvider.addQuiz({
    categoryId: category,
    content: question,
    answer: answer.toString().toUpperCase(),
  });

  alert(response.message);
  location.reload();
}

// 문제 조회
async function fetchQuestionsByCategory() {
  try {
    const json = await adminApiProvider.getList();
    console.log(json);
    //displayQuestions(questions);
    quizListView(json);
  } catch (error) {
    console.log(error);
    if (error instanceof TypeError) {
      console.log("서버 응답이 없음.");
    } else if (
      error instanceof Error &&
      error.message.startsWith("서버 응답 에러")
    ) {
      console.log("서버 응답", await response.text());
    }
  }
}

let fetchedQuestions = [];

// list view
// function quizListView(json) {
//   const tabList = document.querySelectorAll(
//     ".oxBox > .tabcontent > .itemContainer > .container > ul"
//   );
//   const tabContents = document.querySelectorAll(".oxBox > .tabcontent");
//   tabList.forEach((item) => (item.innerHTML = ""));

//   let contentMap = new Map();
//   let tabIdContentMap = new Map();
//   const tabs = document.querySelectorAll("#tabs > button");
//   for (i = 0; i < tabs.length; i++) {
//     contentMap[tabs[i].getAttribute("data-category-id")] = new Array();
//     tabContents[i].setAttribute(
//       "id",
//       tabs[i].getAttribute("data-category-id") + "_content"
//     );
//     tabIdContentMap[tabs[i].innerText] =
//       tabs[i].getAttribute("data-category-id");
//   }

//   json.forEach((item) => {
//     let child = "";

//     child += "<li draggable='true'>";
//     child +=
//       "<span class='index'>" +
//       (contentMap[tabIdContentMap[item["category"]]].length + 1) +
//       "</span>";
//     child += "<span class='title'>" + item["content"] + "</span>";
//     child += "<span class='answerArea'>" + item["answer"] + "</span>";
//     child +=
//       "<button class='deleteBtn' onclick='quizDelete(\"" +
//       item["quizId"] +
//       '", "' +
//       item["content"] +
//       "\")'>삭제</button>";
//     child += "<i class='fa-solid fa-bars'></i>";
//     child += "</li>";
//     contentMap[tabIdContentMap[item["category"]]].push(child);
//   });

//   for (i = 0; i < tabContents.length; i++) {
//     tabList[i].innerHTML =
//       contentMap[tabContents[i].getAttribute("id").split("_")[0]].join("");
//   }

//   fetchedQuestions = json;
// }

function quizListView(json) {
  const tabList = document.querySelectorAll(
    ".oxBox > .tabcontent > .itemContainer > .container > ul"
  );
  const tabContents = document.querySelectorAll(".oxBox > .tabcontent");
  tabList.forEach((item) => (item.innerHTML = ""));

  let contentMap = new Map();
  let tabIdContentMap = new Map();
  const tabs = document.querySelectorAll("#tabs > button");
  for (let i = 0; i < tabs.length; i++) {
    contentMap[tabs[i].getAttribute("data-category-id")] = [];
    tabContents[i].setAttribute(
      "id",
      tabs[i].getAttribute("data-category-id") + "_content"
    );
    tabIdContentMap[tabs[i].innerText] =
      tabs[i].getAttribute("data-category-id");
  }

  json.forEach((item) => {
    let child = document.createElement("li");
    child.setAttribute("draggable", "true");

    let indexSpan = document.createElement("span");
    indexSpan.className = "index";
    indexSpan.textContent = (
      contentMap[tabIdContentMap[item["category"]]].length + 1
    ).toString();

    let titleSpan = document.createElement("span");
    titleSpan.className = "title";
    titleSpan.textContent = item["content"];

    let answerAreaSpan = document.createElement("span");
    answerAreaSpan.className = "answerArea";
    answerAreaSpan.textContent = item["answer"];

    let deleteButton = document.createElement("button");
    deleteButton.className = "deleteBtn";
    deleteButton.setAttribute(
      "onclick",
      `quizDelete("${item["quizId"]}", "${item["content"]}")`
    );
    deleteButton.textContent = "삭제";

    let icon = document.createElement("i");
    icon.className = "fa-solid fa-bars";

    let hiddenDiv = document.createElement("div");
    hiddenDiv.style.display = "none";
    hiddenDiv.textContent = item["quizId"];
    hiddenDiv.className = "quizId";

    child.appendChild(indexSpan);
    child.appendChild(titleSpan);
    child.appendChild(answerAreaSpan);
    child.appendChild(deleteButton);
    child.appendChild(icon);
    child.appendChild(hiddenDiv);

    contentMap[tabIdContentMap[item["category"]]].push(child.outerHTML);
  });

  for (let i = 0; i < tabContents.length; i++) {
    tabList[i].innerHTML =
      contentMap[tabContents[i].getAttribute("id").split("_")[0]].join("");
  }

  fetchedQuestions = json;
}

async function quizDelete(id, title) {
  if (confirm(title + " 을/를 삭제하시겠습니까? ")) {
    adminApiProvider.deleteQuiz(id);
    location.reload();
  }
}

// window.onload = async () => {
//   const initialCategoryId = "adolescence";
//   await fetchQuestionsByCategory(initialCategoryId);
// };
