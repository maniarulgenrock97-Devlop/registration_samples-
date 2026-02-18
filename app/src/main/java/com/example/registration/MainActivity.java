package com.example.registration;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etPassword, etConfirmPassword, etPhone;
    private RadioGroup radioGroupGender;
    private RadioButton radioMale, radioFemale;
    private Spinner spinnerCountry;
    private CheckBox checkBoxTerms;
    private Button buttonRegister;
    private TextView textViewStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initViews();

        // Set click listener
        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });
    }

    private void initViews() {
        // Using TextInputLayout, so we need to get the EditText inside it
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etPhone = findViewById(R.id.etPhone);

        radioGroupGender = findViewById(R.id.radioGroupGender);
        radioMale = findViewById(R.id.radioMale);
        radioFemale = findViewById(R.id.radioFemale);

        spinnerCountry = findViewById(R.id.spinnerCountry);
        checkBoxTerms = findViewById(R.id.checkBoxTerms);
        buttonRegister = findViewById(R.id.buttonRegister);
        textViewStatus = findViewById(R.id.textViewStatus);
    }

    private void registerUser() {
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();

        // Get selected gender
        String gender = "";
        int selectedGenderId = radioGroupGender.getCheckedRadioButtonId();
        if (selectedGenderId == R.id.radioMale) {
            gender = "Male";
        } else if (selectedGenderId == R.id.radioFemale) {
            gender = "Female";
        }

        // Get selected country
        String country = spinnerCountry.getSelectedItem().toString();

        // Check terms
        boolean isTermsAccepted = checkBoxTerms.isChecked();

        // Validate inputs
        if (fullName.isEmpty() || email.isEmpty() || password.isEmpty() ||
                confirmPassword.isEmpty() || phone.isEmpty()) {
            showStatus("Please fill all fields", true);
            return;
        }

        if (!password.equals(confirmPassword)) {
            showStatus("Passwords do not match", true);
            return;
        }

        if (!isTermsAccepted) {
            showStatus("Please accept terms and conditions", true);
            return;
        }

        // If all validations pass
        String message = "Registration Successful!\n" +
                "Name: " + fullName + "\n" +
                "Email: " + email + "\n" +
                "Gender: " + gender + "\n" +
                "Country: " + country;

        showStatus(message, false);
        Toast.makeText(this, "Registration Successful!", Toast.LENGTH_LONG).show();
    }

    private void showStatus(String message, boolean isError) {
        textViewStatus.setText(message);
        textViewStatus.setVisibility(View.VISIBLE);

        if (isError) {
            textViewStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        } else {
            textViewStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        }
    }
}