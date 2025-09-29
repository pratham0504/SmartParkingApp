package com.example.smartparkingapp.utils;

import android.os.Build;

public class Constants {

    // ✅ Emulator detection logic
    private static final boolean IS_EMULATOR = Build.FINGERPRINT.contains("generic")
            || Build.FINGERPRINT.startsWith("unknown")
            || Build.MODEL.contains("Emulator")
            || Build.MODEL.contains("Android SDK built for x86");

    // 🖥️ IP of your Mac (Host) on Wi-Fi network — used by real devices to connect
    private static final String REAL_DEVICE_HOST_IP = "10.136.52.206"; // Your actual host IP

    // 🧪 Special IP for emulator to connect to the host machine
    private static final String EMULATOR_HOST_IP = "10.0.2.2"; // Emulator IP address for localhost

    // 🔗 Dynamic base URL depending on device type
    private static final String HOST_IP = IS_EMULATOR ? EMULATOR_HOST_IP : REAL_DEVICE_HOST_IP;

    // ✅ Final base URL — using port 8000
    public static final String BASE_URL = "http://" + HOST_IP + ":8000/";

    // 🔐 Authentication
    public static final String LOGIN_URL = BASE_URL + "auth/login.php";
    public static final String REGISTER_URL = BASE_URL + "auth/register.php";

    // 🅿️ Parking Spot Management
    public static final String ADD_SPOT_URL = BASE_URL + "spots/add_spot.php";
    public static final String GET_SPOTS_URL = BASE_URL + "spots/get_spots.php";
    public static final String UPDATE_SPOT_STATUS_URL = BASE_URL + "spots/update_spot_status.php";

    // 📜 History
    public static final String GET_HISTORY_URL = BASE_URL + "history/get_history.php";

    // Relative endpoint paths
    public static final String LOGIN_ENDPOINT = "auth/login.php";
    public static final String REGISTER_ENDPOINT = "auth/register.php";
}