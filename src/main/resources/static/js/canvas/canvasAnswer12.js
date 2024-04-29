const quizIndex = 11;

async function init() {
  const qrcode = localStorage.getItem(`qr-${quizIndex}-key`);

  answerList = await adminApiProvider.getCanvasAnswer(qrcode);

  console.log("answerList", answerList);

  const imageListContainer = document.getElementById("imageList");
  // const storedImages = JSON.parse(localStorage.getItem("storedImages")) || [];

  const answerCount = localStorage.getItem("answerCount") || "5";

  answerList.splice(0, parseInt(answerCount)).forEach((imageDataUrl, index) => {
    const img = document.createElement("img");
    img.src = imageDataUrl.url;
    img.alt = "전송된 이미지 " + (index + 1);
    imageListContainer.appendChild(img);
  });

  // question = document.getElementById("question-content");
  // question.textContent = quizList[quizPage].content;
}

window.onload = init;
