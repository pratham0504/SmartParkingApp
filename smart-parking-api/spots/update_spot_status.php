<?php
include_once '../config/db_config.php';
include_once '../utils/response.php';

header("Content-Type: application/json");

// Read input
$data = json_decode(file_get_contents("php://input"));

// Check if spot_name is provided
if (isset($data->spot_name)) {
    $spotName = $data->spot_name;
    $csvFile = '../data/mumbai_parking.csv'; // path to your CSV file

    if (!file_exists($csvFile)) {
        echo jsonResponse(true, "CSV file not found");
        exit;
    }

    $rows = [];
    $found = false;

    // Read the CSV file
    if (($handle = fopen($csvFile, 'r')) !== false) {
        while (($row = fgetcsv($handle)) !== false) {
            if (isset($row[2]) && trim($row[2], "\"") === $spotName) { // Assuming Name is in 3rd column (index 2)
                $found = true;
                if (isset($row[8])) { // TOTAL at index 7
                    $total = (int) trim($row[8], "\""); // Remove quotes and cast to int
                    if ($total > 0) {
                        $total--; // Decrease by 1
                        $row[8] = '"' . $total . '"'; // Add quotes again
                    }
                }
            }
            $rows[] = $row;
        }
        fclose($handle);
    }

    if (!$found) {
        echo jsonResponse(true, "Spot not found");
        exit;
    }

    // Write back to the CSV
    if (($handle = fopen($csvFile, 'w')) !== false) {
        foreach ($rows as $row) {
            fputcsv($handle, $row);
        }
        fclose($handle);
        echo jsonResponse(false, "Spot reserved successfully");
    } else {
        echo jsonResponse(true, "Failed to update CSV");
    }

} else {
    echo jsonResponse(true, "Invalid input");
}
?>