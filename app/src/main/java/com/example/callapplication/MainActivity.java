package com.example.callapplication;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/**
 * MainActivity - Enhanced Call Application with Runtime Permissions
 *
 * Features:
 * - Runtime permission handling for Android 6.0+
 * - Input validation for phone numbers
 * - Comprehensive error handling
 * - Phone state monitoring
 * - User-friendly feedback messages
 *
 * @author Kevin Lemein
 * @course MIS6120 - Mobile Computing
 */
public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private static final int PERMISSION_REQUEST_CALL_PHONE = 1;
    private static final int PERMISSION_REQUEST_READ_PHONE_STATE = 2;

    private Button callButton;
    private EditText phoneNumberInput;
    private TelephonyManager telephonyManager;
    private PhoneStateListener phoneStateListener;
    private String pendingPhoneNumber = null; // Store number if permission denied initially

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d(TAG, "onCreate: Initializing Call Application");

        // Initialize UI components
        initializeViews();

        // Setup telephony manager for monitoring call state
        setupTelephonyManager();

        // Setup click listeners
        setupListeners();
    }

    /**
     * Initialize all UI components
     */
    private void initializeViews() {
        try {
            callButton = findViewById(R.id.button);
            phoneNumberInput = findViewById(R.id.phoneNumberInput);

            if (callButton == null) {
                Log.e(TAG, "initializeViews: Call button not found in layout");
                showToast("Error: UI components not properly initialized");
            }
        } catch (Exception e) {
            Log.e(TAG, "initializeViews: Error initializing views", e);
            showToast("Error initializing application: " + e.getMessage());
        }
    }

    /**
     * Setup telephony manager to monitor phone state
     */
    private void setupTelephonyManager() {
        try {
            telephonyManager = (TelephonyManager) getSystemService(TELEPHONY_SERVICE);

            if (telephonyManager == null) {
                Log.e(TAG, "setupTelephonyManager: TelephonyManager not available");
                return;
            }

            // Create phone state listener
            phoneStateListener = new PhoneStateListener() {
                @Override
                public void onCallStateChanged(int state, String phoneNumber) {
                    super.onCallStateChanged(state, phoneNumber);
                    handleCallStateChange(state, phoneNumber);
                }
            };

            // Request permission to read phone state
            requestPhoneStatePermission();

        } catch (Exception e) {
            Log.e(TAG, "setupTelephonyManager: Error setting up telephony manager", e);
        }
    }

    /**
     * Handle phone call state changes
     */
    private void handleCallStateChange(int state, String phoneNumber) {
        switch (state) {
            case TelephonyManager.CALL_STATE_IDLE:
                Log.d(TAG, "Call State: IDLE");
                break;
            case TelephonyManager.CALL_STATE_RINGING:
                Log.d(TAG, "Call State: RINGING - Incoming call from " + phoneNumber);
                break;
            case TelephonyManager.CALL_STATE_OFFHOOK:
                Log.d(TAG, "Call State: OFFHOOK - Call in progress");
                break;
            default:
                Log.d(TAG, "Call State: UNKNOWN");
        }
    }

    /**
     * Setup button click listeners
     */
    private void setupListeners() {
        if (callButton != null) {
            callButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    handleCallButtonClick();
                }
            });
        }
    }

    /**
     * Handle call button click with validation and permission checks
     */
    private void handleCallButtonClick() {
        try {
            // Get phone number from input or use default
            String phoneNumber = getPhoneNumber();

            // Validate phone number
            if (!isValidPhoneNumber(phoneNumber)) {
                showToast("Please enter a valid phone number");
                return;
            }

            // Store phone number for later use if permission needed
            pendingPhoneNumber = phoneNumber;

            // Check if we have permission to make calls
            if (checkCallPermission()) {
                makePhoneCall(phoneNumber);
            } else {
                requestCallPermission();
            }

        } catch (Exception e) {
            Log.e(TAG, "handleCallButtonClick: Error processing call", e);
            showToast("Error: " + e.getMessage());
        }
    }

    /**
     * Get phone number from input field or use default
     */
    private String getPhoneNumber() {
        if (phoneNumberInput != null && phoneNumberInput.getText().length() > 0) {
            return phoneNumberInput.getText().toString().trim();
        }
        // Default number from original code
        return "+254793020804";
    }

    /**
     * Validate phone number format
     * Accepts formats: +254XXXXXXXXX, 254XXXXXXXXX, 07XXXXXXXX, 01XXXXXXXX
     */
    private boolean isValidPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            return false;
        }

        // Remove spaces and dashes
        phoneNumber = phoneNumber.replaceAll("[\\s-]", "");

        // Check Kenyan number formats
        // +254XXXXXXXXX (international format)
        // 254XXXXXXXXX (without +)
        // 07XXXXXXXX or 01XXXXXXXX (local format)
        return phoneNumber.matches("^\\+?254[17]\\d{8}$") ||
                phoneNumber.matches("^0[17]\\d{8}$");
    }

    /**
     * Check if CALL_PHONE permission is granted
     */
    private boolean checkCallPermission() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                == PackageManager.PERMISSION_GRANTED;
    }

    /**
     * Request CALL_PHONE permission
     */
    private void requestCallPermission() {
        // Check if we should show rationale
        if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                Manifest.permission.CALL_PHONE)) {

            // Show explanation dialog
            showPermissionRationaleDialog();
        } else {
            // Request permission directly
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CALL_PHONE},
                    PERMISSION_REQUEST_CALL_PHONE);
        }
    }

    /**
     * Show dialog explaining why we need the permission
     */
    private void showPermissionRationaleDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Permission Required")
                .setMessage("This app needs permission to make phone calls. " +
                        "This allows you to directly call contacts from the app.")
                .setPositiveButton("Grant Permission", (dialog, which) -> {
                    ActivityCompat.requestPermissions(MainActivity.this,
                            new String[]{Manifest.permission.CALL_PHONE},
                            PERMISSION_REQUEST_CALL_PHONE);
                })
                .setNegativeButton("Cancel", (dialog, which) -> {
                    showToast("Permission denied. Cannot make calls.");
                    dialog.dismiss();
                })
                .create()
                .show();
    }

    /**
     * Request READ_PHONE_STATE permission for monitoring call state
     */
    private void requestPhoneStatePermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_PHONE_STATE)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.READ_PHONE_STATE},
                    PERMISSION_REQUEST_READ_PHONE_STATE);
        } else {
            // Permission already granted, start listening
            registerPhoneStateListener();
        }
    }

    /**
     * Register phone state listener if permission granted
     */
    private void registerPhoneStateListener() {
        if (telephonyManager != null && phoneStateListener != null) {
            try {
                telephonyManager.listen(phoneStateListener, PhoneStateListener.LISTEN_CALL_STATE);
                Log.d(TAG, "Phone state listener registered successfully");
            } catch (SecurityException e) {
                Log.e(TAG, "registerPhoneStateListener: Permission denied", e);
            } catch (Exception e) {
                Log.e(TAG, "registerPhoneStateListener: Error registering listener", e);
            }
        }
    }

    /**
     * Make the actual phone call
     */
    private void makePhoneCall(String phoneNumber) {
        try {
            Log.d(TAG, "makePhoneCall: Attempting to call " + phoneNumber);

            // Create intent with ACTION_CALL
            Intent phoneIntent = new Intent(Intent.ACTION_CALL);
            phoneIntent.setData(Uri.parse("tel:" + phoneNumber));

            // Check if there's an app to handle the call
            if (phoneIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(phoneIntent);
                showToast("Calling " + phoneNumber);
            } else {
                Log.e(TAG, "makePhoneCall: No app found to handle phone calls");
                showToast("No phone app found on this device");
            }

        } catch (SecurityException e) {
            Log.e(TAG, "makePhoneCall: Permission denied", e);
            showToast("Permission denied to make calls");
            requestCallPermission();
        } catch (android.content.ActivityNotFoundException e) {
            Log.e(TAG, "makePhoneCall: Phone activity not found", e);
            showToast("Unable to make call. Phone app not found.");
        } catch (Exception e) {
            Log.e(TAG, "makePhoneCall: Unexpected error", e);
            showToast("Error making call: " + e.getMessage());
        }
    }

    /**
     * Handle permission request results
     */
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        switch (requestCode) {
            case PERMISSION_REQUEST_CALL_PHONE:
                handleCallPermissionResult(grantResults);
                break;

            case PERMISSION_REQUEST_READ_PHONE_STATE:
                handlePhoneStatePermissionResult(grantResults);
                break;

            default:
                Log.w(TAG, "onRequestPermissionsResult: Unknown request code " + requestCode);
        }
    }

    /**
     * Handle CALL_PHONE permission result
     */
    private void handleCallPermissionResult(int[] grantResults) {
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            Log.d(TAG, "CALL_PHONE permission granted");
            showToast("Permission granted");

            // Make the call if we have a pending number
            if (pendingPhoneNumber != null) {
                makePhoneCall(pendingPhoneNumber);
                pendingPhoneNumber = null;
            }
        } else {
            Log.w(TAG, "CALL_PHONE permission denied");
            showToast("Permission denied. Cannot make calls.");

            // Check if user selected "Don't ask again"
            if (!ActivityCompat.shouldShowRequestPermissionRationale(this,
                    Manifest.permission.CALL_PHONE)) {
                showSettingsDialog();
            }
        }
    }

    /**
     * Handle READ_PHONE_STATE permission result
     */
    private void handlePhoneStatePermissionResult(int[] grantResults) {
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            Log.d(TAG, "READ_PHONE_STATE permission granted");
            registerPhoneStateListener();
        } else {
            Log.w(TAG, "READ_PHONE_STATE permission denied");
        }
    }

    /**
     * Show dialog to direct user to settings if permission permanently denied
     */
    private void showSettingsDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Permission Required")
                .setMessage("You have permanently denied the call permission. " +
                        "Please enable it in Settings to use this feature.")
                .setPositiveButton("Open Settings", (dialog, which) -> {
                    Intent intent = new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    intent.setData(Uri.parse("package:" + getPackageName()));
                    startActivity(intent);
                })
                .setNegativeButton("Cancel", null)
                .create()
                .show();
    }

    /**
     * Helper method to show toast messages
     */
    private void showToast(String message) {
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            showToast("Settings clicked");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // Unregister phone state listener
        if (telephonyManager != null && phoneStateListener != null) {
            try {
                telephonyManager.listen(phoneStateListener, PhoneStateListener.LISTEN_NONE);
                Log.d(TAG, "Phone state listener unregistered");
            } catch (Exception e) {
                Log.e(TAG, "onDestroy: Error unregistering listener", e);
            }
        }
    }
}