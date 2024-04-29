let originalWords = [];
let words = [];

// css변경
document.addEventListener("DOMContentLoaded", function () {
  const timeOptions = document.querySelectorAll(".timeSelect > div");

  timeOptions.forEach(function (option) {
    option.addEventListener("click", function () {
      timeOptions.forEach(function (opt) {
        opt.classList.remove("clicked");
      });

      this.classList.add("clicked");
    });
  });
});

//시간 선택 저장
document.addEventListener("DOMContentLoaded", function () {
  const timeOptions = document.querySelectorAll(".timeSelect > div");
  const startButton = document.getElementById("startButton");
  const modal = document.getElementById("modal");
  const modalCloseBtn = document.getElementById("modal-close-btn");

  let selectedTime = "";

  function isTimeOptionClicked() {
    return selectedTime !== "";
  }

  timeOptions.forEach(function (option) {
    option.addEventListener("click", function () {
      selectedTime = this.querySelector("h2").textContent.trim();
    });
  });

  startButton.addEventListener("click", function (event) {
    event.preventDefault();

    if (!isTimeOptionClicked()) {
      modal.style.display = "block";
    } else {
      const href = this.getAttribute("href");
      window.location.href = `${href}?time=${selectedTime}`;
    }
  });

  modalCloseBtn.addEventListener("click", function () {
    modal.style.display = "none";
  });

  window.onclick = function (event) {
    if (event.target == modal) {
      modal.style.display = "none";
    }
  };
});

//시간 넣기
document.addEventListener("DOMContentLoaded", function () {
  function getTimeFromURL() {
    const urlParams = new URLSearchParams(window.location.search);
    return parseInt(urlParams.get("time"));
  }

  function formatTime(minutes) {
    const mins = Math.floor(minutes);
    const secs = Math.floor((minutes - mins) * 60);
    return `${mins}:${secs < 10 ? "0" : ""}${secs}`;
  }

  // 타이머를 설정
  function startTimer(duration) {
    const timeOutElement = document.querySelector(".timeOut");
    let timeRemaining = duration;

    const timerInterval = setInterval(function () {
      timeRemaining--;
      if (timeRemaining >= 0) {
        const formattedTime = formatTime(timeRemaining / 60);
        timeOutElement.textContent = formattedTime;
      } else {
        clearInterval(timerInterval);
        window.location.href = "boardFail.html";
      }
    }, 1000);
  }

  const time = getTimeFromURL();
  if (!isNaN(time)) {
    const durationInSeconds = time * 60;
    startTimer(durationInSeconds);
  }
});

// 게임 시작
document.addEventListener("DOMContentLoaded", async function () {
  const categoryName = localStorage.getItem("selectedCategory");
  const answerBox = document.querySelector(".answerBox");

  try {
    const response = await adminApiProvider.getKeywordsByCategory(categoryName);
    originalWords = response.keywords.map((item) => item.content);
    words = response.keywords.reduce(
      (acc, item) => acc.concat([item.content, item.content]),
      []
    );
    words.push("⭐");

    console.log(1, words);
    console.log(2, originalWords);

    if (answerBox) {
      answerBox.innerHTML = originalWords
        .map((keyword) => `<p>${keyword}</p>`)
        .join("");
    }

    startGame();
  } catch (error) {
    console.error("Error fetching keywords:", error);
  }
});

let grid = document.getElementById("grid");
let selected = [];
let revealed = [];
let matchedWords = [];

// 배열 섞기
function shuffleArray(array) {
  for (let i = array.length - 1; i > 0; i--) {
    const j = Math.floor(Math.random() * (i + 1));
    [array[i], array[j]] = [array[j], array[i]];
  }
}

// 게임 시작
function startGame() {
  shuffleArray(words);
  grid.innerHTML = ""; // 기존의 카드를 지웁니다.
  for (let i = 0; i < words.length; i++) {
    let card = document.createElement("div");
    card.classList.add("card");
    card.dataset.index = i;
    card.textContent = "?";
    card.addEventListener("click", flipCard);
    grid.appendChild(card);
  }
}

// 카드 뒤집기
function flipCard() {
  let index = this.dataset.index;
  if (revealed.includes(index)) return;

  this.textContent = words[index];
  this.classList.add("flipped");

  //사운드 재생
  playClickSound();

  selected.push({ element: this, value: words[index], index });

  if (selected.length === 2) {
    setTimeout(checkMatch, 200);
  }
}

// 일치 여부 확인
function checkMatch() {
  const [card1, card2] = selected;

  if (card1.value === card2.value) {
    revealed.push(card1.index, card2.index);
    matchedWords.push(card1.value);
    updateMatchedWords();

    // 일치한 단어 업데이트 시 사운드 재생
    playSuccessSound();

    if (matchedWords.length === 4) {
      setTimeout(() => {
        window.location.href = "boardEducationSuccess.html";
      }, 1000);
    }
  } else {
    // 매칭되지 않으면 0.3초 후에 다시 원래의 CSS로 변경
    setTimeout(() => {
      card1.element.textContent = "?";
      card2.element.textContent = "?";
      card1.element.classList.remove("flipped");
      card2.element.classList.remove("flipped");
    }, 300);
  }

  selected = [];

  if (revealed.length === words.length) {
    alert("Congratulations! You've won!");
    grid.innerHTML = "";
    revealed = [];
    startGame();
  }
}

// 일치한 단어 업데이트
function updateMatchedWords() {
  const wordList = document.querySelectorAll(".wordList h3");
  matchedWords.forEach((word, index) => {
    wordList[index].textContent = word;
  });
}

function playClickSound() {
  const sound = new Audio("/assets/sound/click.mp3");
  sound.play();
}

function playSuccessSound() {
  const sound = new Audio("/assets/sound/success.mp3");
  sound.play();
}

startGame();

function goBack() {
  window.history.back();
}

function goToBoardGameVer() {
  window.location.href = "boardEducationVer.html";
}

function goToBoardGame() {
  window.location.href = "boardGame.html";
}
