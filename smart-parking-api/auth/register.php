<?php
// Enable error reporting (disable in production)
ini_set('display_errors', 1);
error_reporting(E_ALL);

// Set response header
header('Content-Type: application/json');

// Include DB config and response helper
include_once('../config/db_config.php');
include_once('../utils/response.php');

// Extract POST data directly
$name = isset($_POST['name']) ? $_POST['name'] : '';
$email = isset($_POST['email']) ? $_POST['email'] : '';
$password = isset($_POST['password']) ? $_POST['password'] : '';

// Validate input
if (empty($name) || empty($email) || empty($password)) {
    echo json_encode(array(
        'success' => false,
        'message' => "Name, email, and password are required."
    ));
    exit();
}

try {
    // DB connection
    $database = new Database();
    $conn = $database->getConnection();

    if (!$conn) {
        echo json_encode(array(
            'success' => false,
            'message' => "Database connection failed."
        ));
        exit();
    }

    // Check if user already exists
    $stmt = $conn->prepare("SELECT id FROM users WHERE email = ?");
    $stmt->bindParam(1, $email);
    $stmt->execute();

    if ($stmt->rowCount() > 0) {
        echo json_encode(array(
            'success' => false,
            'message' => "User already exists."
        ));
    } else {
        // Insert new user - WARNING: Storing plain password — for testing only!
        $stmt = $conn->prepare("INSERT INTO users (name, email, password) VALUES (?, ?, ?)");
        $stmt->bindParam(1, $name);
        $stmt->bindParam(2, $email);
        $stmt->bindParam(3, $password); // Not hashed!

        if ($stmt->execute()) {
            echo json_encode(array(
                'success' => true,
                'message' => "Registration successful."
            ));
        } else {
            // Log error
            $error = $stmt->errorInfo();
            echo json_encode(array(
                'success' => false,
                'message' => "Registration failed. Error executing query: " . $error[2]
            ));
        }
    }

    $stmt = null;
    $conn = null;

} catch (Exception $e) {
    echo json_encode(array(
        'success' => false,
        'message' => "Server error: " . $e->getMessage()
    ));
}
?>