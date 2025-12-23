function previewImage(input, id) {
    let file = input.files[0];
    let reader = new FileReader();

    reader.onload = function (e) {
        document.getElementById(id).src = e.target.result;
        document.getElementById(id).style.display = "block";
    };

    reader.readAsDataURL(file);
}