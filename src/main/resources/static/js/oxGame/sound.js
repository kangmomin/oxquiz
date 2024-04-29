// document.addEventListener("DOMContentLoaded", function () {
//   const soundOn = document.querySelector(".sound");
//   const soundOff = document.querySelector(".soundOff");

//   soundOn.addEventListener("click", function () {
//     soundOn.style.display = "none";
//     soundOff.style.display = "inline";
//   });

//   soundOff.addEventListener("click", function () {
//     soundOff.style.display = "none";
//     soundOn.style.display = "inline";
//   });
// });

function goBack() {
  window.location.href = "/index.html";
}

document.addEventListener("DOMContentLoaded", function () {
  var selectBtns = document.querySelectorAll(".selectBtna");

  selectBtns.forEach(function (btn) {
    btn.addEventListener("click", function (event) {
      var sound = new Audio("/assets/sound/click.mp3");
      sound.play();
      setTimeout(function () {
        window.location.href = btn.querySelector("a").getAttribute("href");
      }, 700);
      event.preventDefault();
    });
  });
});

document.addEventListener("DOMContentLoaded", function () {
  var selectBtns = document.querySelectorAll(".selectBtna");

  selectBtns.forEach(function (btn) {
    btn.addEventListener("click", function (event) {
      var sound = new Audio("/assets/sound/click.mp3");
      sound.play();
      setTimeout(function () {
        window.location.href = btn.querySelector("a").getAttribute("href");
      }, 700);
      event.preventDefault();
    });
  });
});
