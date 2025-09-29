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
$email = isset($_POST['email']) ? $_POST['email'] : '';
$password = isset($_POST['password']) ? $_POST['password'] : '';

// Validate input
if (empty($email) || empty($password)) {
    echo json_encode(array(
        'success' => false,
        'message' => "Email and password are required."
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

    // Prepare and execute query to check the user's credentials
    $stmt = $conn->prepare("SELECT id, email, password FROM users WHERE email = ?");
    $stmt->bindParam(1, $email);
    $stmt->execute();

    if ($stmt->rowCount() > 0) {
        $user = $stmt->fetch(PDO::FETCH_ASSOC);

        // Check if the plain text password matches
        if ($password == $user['password']) {
            // Password is correct
            echo json_encode(array(
                'success' => true,
                'message' => "Login successful.",
                'user' => array(
                    'id' => $user['id'],
                    'email' => $user['email']
                )
            ));
        } else {
            // Invalid password
            echo json_encode(array(
                'success' => false,
                'message' => "Invalid email or password."
            ));
        }
    } else {
        // Invalid email
        echo json_encode(array(
            'success' => false,
            'message' => "Invalid email or password."
        ));
    }

    // Clean up
    $stmt = null;
    $conn = null;

} catch (Exception $e) {
    // Handle server error
    echo json_encode(array(
        'success' => false,
        'message' => "Server error: " . $e->getMessage()
    ));
}
?>