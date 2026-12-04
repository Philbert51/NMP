<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");
require_once "koneksi.php";

if (isset($_POST['id']) && isset($_POST['delta'])) {
    $id = (int) $_POST['id'];
    $delta = (int) $_POST['delta'];

    $stmt = $conn->prepare("UPDATE products SET stock = GREATEST(stock + ?, 0) WHERE id = ?");
    $stmt->bind_param("ii", $delta, $id);
    $stmt->execute();

    if ($stmt->affected_rows >= 0) {
        echo json_encode(["result" => "SUCCESS", "message" => "stock updated"]);
    } else {
        echo json_encode(["result" => "ERROR", "message" => "update failed"]);
    }
} else {
    echo json_encode(["result" => "ERROR", "message" => "id and delta are required"]);
}
?>