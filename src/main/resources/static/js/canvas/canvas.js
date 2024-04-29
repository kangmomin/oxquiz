const canvas = document.getElementById("drawingCanvas");
const context = canvas.getContext("2d");
let isDrawing = false;
let currentColor = "black";
let eraserMode = false;

function startDrawing(e) {
  isDrawing = true;
  draw(e);
}

function stopDrawing() {
  isDrawing = false;
  context.beginPath();
}

function draw(e) {
  if (!isDrawing) return;
  const x = e.touches
    ? e.touches[0].clientX - canvas.offsetLeft
    : e.clientX - canvas.offsetLeft;
  const y = e.touches
    ? e.touches[0].clientY - canvas.offsetTop
    : e.clientY - canvas.offsetTop;

  context.lineCap = "round";
  if (eraserMode) {
    context.strokeStyle = "#ffffff";
    context.lineWidth = 20;
  } else {
    context.strokeStyle = currentColor;
    context.lineWidth = 5;
  }
  context.lineTo(x, y);
  context.stroke();
  context.beginPath();
  context.moveTo(x, y);
}

canvas.addEventListener("mousedown", startDrawing);
canvas.addEventListener("mouseup", stopDrawing);
canvas.addEventListener("mousemove", draw);
canvas.addEventListener("touchstart", startDrawing);
canvas.addEventListener("touchend", stopDrawing);
canvas.addEventListener("touchmove", draw);

async function sendImageData() {
  const imageDataUrl = canvas.toDataURL("image/png", 0.01);

  const urlParams = new URLSearchParams(window.location.search);
  const qrcode = urlParams.get("qrcode");

  const body = {
    url: imageDataUrl,
  };

  await adminApiProvider.saveCanvasAnswer(qrcode, body);

  window.location.href = "./canvasSubmission.html";
}

function clearCanvas() {
  context.clearRect(0, 0, canvas.width, canvas.height);
}

function setColor(color) {
  currentColor = color;
  const colorButtons = document.querySelectorAll(".color-button");
  colorButtons.forEach((button) => {
    button.classList.remove("active");
    if (button.style.backgroundColor === color) {
      button.classList.add("active");
    }
  });
}

const brushButton = document.querySelector(".canvasTool button:first-child");
brushButton.addEventListener("click", function () {
  setBrushMode();
});

function setBrushMode() {
  eraserMode = false;
  const eraserButton = document.querySelector(
    ".canvasTool button:nth-child(2)"
  );
  eraserButton.classList.remove("active");
}

function setEraser() {
  eraserMode = !eraserMode;
  const eraserButton = document.querySelector(
    ".canvasTool button:nth-child(2)"
  );
  if (eraserMode) {
    eraserButton.classList.add("active");
  } else {
    eraserButton.classList.remove("active");
  }
}

//스크롤 막기
var touchstartY = 0;
var touchstartScrollY = 0;

window.addEventListener(
  "touchstart",
  function (event) {
    touchstartY = event.changedTouches[0].screenY;
    touchstartScrollY = window.pageYOffset;
  },
  { passive: true }
);

window.addEventListener(
  "touchmove",
  function (event) {
    var touchmoveY = event.changedTouches[0].screenY;
    if (touchmoveY > touchstartY) {
      event.preventDefault();
    } else if (
      touchmoveY < touchstartY &&
      window.pageYOffset <= touchstartScrollY
    ) {
      event.preventDefault();
    }
  },
  { passive: false }
);

window.addEventListener("resize", function () {
  if (window.pageYOffset > 0) {
    window.scrollTo(0, 0);
  }
});

window.addEventListener("orientationchange", function () {
  if (window.pageYOffset > 0) {
    window.scrollTo(0, 0);
  }
});

function goBack() {
  window.history.back();
}
