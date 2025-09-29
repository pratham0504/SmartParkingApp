<?php
// Database connection class using PDO
class Database {
    private $host = "localhost";
    private $db_name = "smart_parking_db"; // Your DB name
    private $username = "root";            // Your MySQL username
    private $password = "P_ved@2004";      // Your MySQL password
    private $conn;

    // Method to establish and return the database connection
    public function getConnection() {
        $this->conn = null;

        // DSN for PDO (MySQL)
        $dsn = "mysql:host={$this->host};dbname={$this->db_name};charset=utf8mb4";

        // PDO options
        $options = [
            PDO::ATTR_ERRMODE            => PDO::ERRMODE_EXCEPTION,  // Set error mode to exceptions
            PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC,        // Fetch results as associative arrays
            PDO::ATTR_EMULATE_PREPARES   => false                     // Disable emulated prepares for better security
        ];

        try {
            // Create a new PDO instance
            $this->conn = new PDO($dsn, $this->username, $this->password, $options);
        } catch (PDOException $exception) {
            // Return error message if connection fails
            echo json_encode([
                'status' => 'error',
                'message' => 'Database connection failed: ' . $exception->getMessage()
            ]);
            exit;
        }

        return $this->conn;
    }
}
?>