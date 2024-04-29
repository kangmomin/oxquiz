function populateBoard(boardData) {
  const boardContainers = document.querySelectorAll(".board3x3 .gameCategory");

  boardData.forEach((boardItem, index) => {
    if (index < boardContainers.length) {
      const categoryInputs =
        boardContainers[index].querySelectorAll(".gameCategoryName");
      const keywordInputs = boardContainers[index].querySelectorAll(
        ".gameCategoryKeyword"
      );

      if (categoryInputs.length > 0) {
        categoryInputs[0].value = boardItem.categoryName;
      }

      boardItem.keywords.forEach((keyword, keywordIndex) => {
        if (keywordIndex < keywordInputs.length) {
          keywordInputs[keywordIndex].value = keyword;
        }
      });
    }
  });
}

//main tab
async function openMainTab(tabName) {
  var i, tabcontent, tablinks;
  tabcontent = document.getElementsByClassName("tab");
  for (i = 0; i < tabcontent.length; i++) {
    tabcontent[i].style.display = "none";
  }

  document.getElementById(tabName).style.display = "block";
  var allTabs = document.getElementsByClassName("mainTab");
  for (i = 0; i < allTabs.length; i++) {
    allTabs[i].classList.remove("active");
  }
  document
    .querySelector('.mainTab[data-tab="' + tabName + '"]')
    .classList.add("active");

  if (tabName === "3x3Game") {
    const boardData = await adminApiProvider.getBoardList();
    populateBoard(boardData);
  }
}

openMainTab("oxQuiz");

document.addEventListener("DOMContentLoaded", async function () {
  var tabContents = document.querySelectorAll(".tabcontent");
  tabContents.forEach(function (tabContent) {
    tabContent.style.display = "none";
  });

  document.getElementById("adolescence").style.display = "block";
  document.querySelector("#tabs .tablink").classList.add("active");

  //TODO: 2번
  const categories = await adminApiProvider.getQuizCategoryList();
  console.log("categories", categories);

  // Function to update category labels
  function updateCategoryLabels(categories) {
    categories.forEach((category, index) => {
      const labelId = `category-${index + 1}-label`;
      const label = document.getElementById(labelId);

      if (label) {
        label.textContent = category.categoryName;
      }
    });
  }

  // Call the function with your categories data
  updateCategoryLabels(categories);

  loadEduSettingsFromLocalStorage();
  loadGameListSettingsFromLocalStorage();
});

function openTab(evt, tabName) {
  var i, tabcontent, tablinks;
  tabcontent = document.getElementsByClassName("tabcontent");
  for (i = 0; i < tabcontent.length; i++) {
    tabcontent[i].style.display = "none";
  }
  tablinks = document.getElementsByClassName("tablink");
  for (i = 0; i < tablinks.length; i++) {
    tablinks[i].classList.remove("active");
  }
  document.getElementById(tabName).style.display = "block";
  evt.currentTarget.classList.add("active");
}

//드래그 앤 드롭
const lists = [
  document.getElementById("adolescenceList"),
  document.getElementById("contraceptionList"),
  document.getElementById("sexualViolenceList"),
  document.getElementById("sensitivityList"),
];

let draggedItem = null;

function updateIndexes(list) {
  const items = list.querySelectorAll("li");
  items.forEach((item, index) => {
    item.querySelector(".index").textContent = index + 1;
  });
}

function addDragDropListeners(list) {
  list.addEventListener("dragstart", function (event) {
    draggedItem = event.target;
    event.target.style.opacity = "0.5";
  });

  list.addEventListener("dragend", function (event) {
    event.target.style.opacity = "";
    draggedItem = null;
    updateIndexes(list);
  });

  list.addEventListener("dragover", function (event) {
    event.preventDefault();
  });

  list.addEventListener("drop", function (event) {
    event.preventDefault();
    const target = event.target.closest("li");
    if (draggedItem && target && draggedItem !== target) {
      const rect = target.getBoundingClientRect();
      const offset = event.clientY - rect.top;
      const isAfter = offset > target.offsetHeight / 2;

      if (isAfter) {
        list.insertBefore(draggedItem, target.nextElementSibling);
      } else {
        list.insertBefore(draggedItem, target);
      }
      updateIndexes(list);
    }
  });
}

lists.forEach(addDragDropListeners);

function saveEduSettingsToLocalStorage() {
  // const questionCount = document.getElementById("questionCount").value;
  const answerCount = document.getElementById("answerCount").value;

  // localStorage.setItem("questionCount", questionCount);
  localStorage.setItem("answerCount", answerCount);

  alert("수업용 리스트 설정이 저장되었습니다.");
}

document
  .getElementById("saveEduSettings")
  .addEventListener("click", saveEduSettingsToLocalStorage);

function loadEduSettingsFromLocalStorage() {
  // const savedQuestionCount = localStorage.getItem("questionCount");
  const savedAnswerCount = localStorage.getItem("answerCount");

  // if (savedQuestionCount !== null) {
  //   document.getElementById("questionCount").value = savedQuestionCount;
  // }

  if (savedAnswerCount !== null) {
    document.getElementById("answerCount").value = savedAnswerCount;
  }
}

// document.addEventListener("DOMContentLoaded", function () {
//   loadEduSettingsFromLocalStorage();
// });

function saveGameListSettings() {
  const gameListCategories = document.querySelectorAll("#inputFields > div");
  gameListCategories.forEach((categoryDiv, index) => {
    const categoryLabel = categoryDiv.querySelector("label").textContent;
    const inputs = categoryDiv.querySelectorAll("input[type='text']");
    inputs.forEach((input, inputIndex) => {
      const key = `category-${index + 1}-input-${inputIndex + 1}`;
      localStorage.setItem(key, input.value);
      console.log(key + " : " + input.value);
    });
  });
  alert("게임용 리스트 설정이 저장되었습니다.");
}

document
  .getElementById("saveButton")
  .addEventListener("click", saveGameListSettings);

function loadGameListSettingsFromLocalStorage() {
  const gameListCategories = document.querySelectorAll("#inputFields > div");
  gameListCategories.forEach((categoryDiv, index) => {
    const inputs = categoryDiv.querySelectorAll("input[type='text']");
    inputs.forEach((input, inputIndex) => {
      const key = `category-${index + 1}-input-${inputIndex + 1}`;
      const savedValue = localStorage.getItem(key);
      if (savedValue !== null) {
        input.value = savedValue;
      }
    });
  });
}

// document.addEventListener("DOMContentLoaded", function() {
//   loadGameListSettingsFromLocalStorage();
//   // Ensure other DOMContentLoaded code here runs as well
// });

async function saveGameData() {
  const gameCategories = document.querySelectorAll(".gameCategory");
  const saveCategoryPayload = [];

  gameCategories.forEach((categoryDiv, index) => {
    const categoryName = categoryDiv.querySelectorAll(".gameCategoryName");
    const keywordInputs = categoryDiv.querySelectorAll(".gameCategoryKeyword");
    const category =
      categoryName.length > 0 ? categoryName[0].value : "카테고리";
    const keywords = Array.from(keywordInputs)
      .map((input) => input.value)
      .filter((keyword) => keyword.trim() !== "");

    if (category.trim() !== "" && keywords.length > 0) {
      saveCategoryPayload.push({
        category: category,
        keywords: keywords,
      });
    }
  });

  let response = await adminApiProvider.saveBoard(saveCategoryPayload);

  alert(response.message);

  window.location.reload();
}

async function saveQuizOrder(ulId) {
  const quizItems = document.querySelectorAll(`#${ulId} li`);
  const orderData = Array.from(quizItems).map((item, index) => {
    const quizId = item.getElementsByClassName("quizId")[0].textContent;
    return {
      quizId: quizId,
      order: index + 1,
    };
  });

  try {
    const response = await adminApiProvider.saveQuizOrder(orderData);
    console.log("저장 성공:", response);
    alert("퀴즈 순서가 저장되었습니다.");
  } catch (error) {
    console.error("저장 실패:", error);
    alert("퀴즈 순서 저장에 실패했습니다.");
  }
}
