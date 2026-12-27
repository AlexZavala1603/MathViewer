function setText(text) {
    var p = document.getElementById("text");
    p.textContent = text;
    M.parseMath(p);
}

function setTextSize(fontSize) {
    $("#text").css("font-size", fontSize + "px");
}

function setTextColor(colorCode) {
    $("#text").css("color", colorCode);
}