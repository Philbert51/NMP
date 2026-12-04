<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");
require_once "koneksi.php";

$required = ["name", "description", "stock", "category", "stockType", "available"]; // fields the app must always send

// stop early if the form is missing a field
foreach ($required as $field) {
    if (!isset($_POST[$field])) {
        echo json_encode(["result" => "ERROR", "message" => "all fields are required"]);
        exit;
    }
}

$name = $_POST['name'];
$description = $_POST['description'];
$stock = (int) $_POST['stock'];
$category = $_POST['category'];
$stockType = $_POST['stockType'];
$available = (int) $_POST['available'];
$imageUrl = null; // file name of the photo, stays empty if no photo was sent

// save the photo into the images folder
if (!empty($_POST['image'])) {
    $imageUrl = time() . ".jpg";
    // create the images folder if it does not exist yet
    if (!is_dir("images")) mkdir("images");
    file_put_contents("images/" . $imageUrl, base64_decode($_POST['image']));
}

$stmt = $conn->prepare("INSERT INTO products (name, description, stock, imageUrl, category, stockType, available) VALUES (?, ?, ?, ?, ?, ?, ?)");
$stmt->bind_param("ssisssi", $name, $description, $stock, $imageUrl, $category, $stockType, $available);

if ($stmt->execute()) {
    echo json_encode(["result" => "SUCCESS", "message" => "product added"]);
} else {
    echo json_encode(["result" => "ERROR", "message" => $stmt->error]);
}
?>
