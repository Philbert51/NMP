<?php
$host = "localhost";
$user = "root";
$password = "";
$database = "myproduct";

// php 8 throws an error instead of returning false when the connection fails
try {
    $conn = mysqli_connect($host, $user, $password, $database);
} catch (mysqli_sql_exception $e) {
    // answer in json so the app can show an error instead of crashing
    header("Content-Type: application/json; charset=utf-8");
    echo json_encode(["result" => "ERROR", "message" => "database connection failed"]);
    exit;
}
?>
