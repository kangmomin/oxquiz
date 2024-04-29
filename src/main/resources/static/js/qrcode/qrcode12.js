const quizNumber = 11;

function goBack() {
  window.history.back();
}

window.onload = async () => {
  const response = await adminApiProvider.getQrcode();
  const qrman = document.getElementById("qrman");

  qrman.src = "data:image/png;base64," + response.qrcode;

  localStorage.setItem(`qr-${quizNumber}-key`, response.uniqueKey);

  const selectedCategory = localStorage.getItem("selectedCategory");

  quizList = await adminApiProvider.getQuizList(selectedCategory);

  question = document.getElementById("question-content");

  question.textContent =
    quizList[quizNumber]?.content || "문제를 생성해주세요.";
};
