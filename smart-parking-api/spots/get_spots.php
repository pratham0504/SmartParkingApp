<?php
include_once '../config/db_config.php';
include_once '../utils/response.php';

header("Content-Type: application/json");

try {
    $database = new Database();
    $db = $database->getConnection();

    $query = "SELECT * FROM parking_spots WHERE status = 'available'";
    $stmt = $db->prepare($query);
    $stmt->execute();

    $spots = $stmt->fetchAll(PDO::FETCH_ASSOC);

    if ($spots && count($spots) > 0) {
        echo jsonResponse(false, "Available spots found", $spots);
    } else {
        echo jsonResponse(true, "No available spots found");
    }
} catch (Exception $e) {
    echo jsonResponse(true, "Server error: " . $e->getMessage());
}
?>