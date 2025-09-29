<?php
/**
 * Helper function to return standardized JSON responses
 *
 * @param bool $error Whether there was an error
 * @param string $message The message to return
 * @return string JSON encoded response
 */
function jsonResponse($error, $message) {
    // Create a proper PHP associative array
    $response = array(
        'success' => !$error,  // Invert error to match Android's "success" field
        'message' => $message
    );

    // Return JSON encoded string with proper content type
    return json_encode($response);
}
?>