<?php
header("Content-Type: application/json");
require_once "koneksi.php";

$result = $conn->query("SELECT * FROM products");
$array = array();
while ($row = $result->fetch_assoc()) { $array[] = $row; }

echo json_encode(["result" => "SUCCESS", "data" => $array]);
