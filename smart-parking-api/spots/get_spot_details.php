<?php
include_once '../config/db_config.php';
include_once '../utils/response.php';

header("Content-Type: application/json");

try {
    $database = new Database();
    $db = $database->getConnection();

    // Check for required parameters
    $requiredParams = ['X', 'Y', 'Name', 'OBJECTID', 'CODE'];
    $missingParams = [];

    foreach ($requiredParams as $param) {
        if (!isset($_POST[$param])) {
            $missingParams[] = $param;
        }
    }

    if (!empty($missingParams)) {
        echo jsonResponse(true, "Missing parameters: " . implode(', ', $missingParams));
        exit;
    }

    // Prepare values
    $X = $_POST['X'];
    $Y = $_POST['Y'];
    $Name = $_POST['Name'];
    $OBJECTID = $_POST['OBJECTID'];
    $CODE = $_POST['CODE'];

    // Query to fetch spot based on unique parameters
    $query = "SELECT * FROM parking_spots
              WHERE X = :X AND Y = :Y AND Name = :Name AND OBJECTID = :OBJECTID AND CODE = :CODE
              LIMIT 1";

    $stmt = $db->prepare($query);
    $stmt->bindParam(':X', $X);
    $stmt->bindParam(':Y', $Y);
    $stmt->bindParam(':Name', $Name);
    $stmt->bindParam(':OBJECTID', $OBJECTID);
    $stmt->bindParam(':CODE', $CODE);
    $stmt->execute();

    if ($stmt->rowCount() > 0) {
        $row = $stmt->fetch(PDO::FETCH_ASSOC);
        echo jsonResponse(false, "Spot details found", $row);
    } else {
        echo jsonResponse(true, "Spot not found");
    }

} catch (Exception $e) {
    echo jsonResponse(true, "Server error: " . $e->getMessage());
}
?>