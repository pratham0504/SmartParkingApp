<?php
include_once '../config/db_config.php';
include_once '../utils/response.php';

header("Content-Type: application/json");

try {
    $database = new Database();
    $db = $database->getConnection();

    $query = "SELECT * FROM parking_history ORDER BY timestamp DESC";
    $stmt = $db->prepare($query);
    $stmt->execute();

    $history = $stmt->fetchAll(PDO::FETCH_ASSOC);

    if ($history && count($history) > 0) {
        echo jsonResponse(false, "History fetched successfully", $history);
    } else {
        echo jsonResponse(true, "No history found");
    }
} catch (Exception $e) {
    echo jsonResponse(true, "Server error: " . $e->getMessage());
}
?>