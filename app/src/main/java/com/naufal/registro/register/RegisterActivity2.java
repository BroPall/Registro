package com.naufal.registro.register;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.text.method.PasswordTransformationMethod;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.naufal.registro.R;

public class RegisterActivity2 extends AppCompatActivity {
//    private ImageView logoView;
    private EditText Tname, Temail, Tnim, Tpw, Tphone, Talamat;
    private Spinner spinnerAgama, spinnerGender;
    private Button buttonRegister;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activityregister);

        // Inisialisasi
        Tname   = findViewById(R.id.edt_FullName);
        Temail  = findViewById(R.id.edt_Email);
        Tnim    = findViewById(R.id.edt_Nim);
        Tpw     = findViewById(R.id.edt_Password);
        Tphone  = findViewById(R.id.edt_Phone);
        Talamat = findViewById(R.id.edt_Alamat);

        spinnerAgama  = findViewById(R.id.spinnerAgama);
        spinnerGender = findViewById(R.id.spinnerGender);

        buttonRegister = findViewById(R.id.buttonRegister);

        Tpw.setTransformationMethod(new PasswordTransformationMethod() {
            @Override
            public CharSequence getTransformation(CharSequence source, View view) {
                return new PasswordCharSequence(source);
            }
            class PasswordCharSequence implements CharSequence {
                private CharSequence mSource;
                public PasswordCharSequence(CharSequence source) {
                    mSource = source;
                }
                public char charAt(int index) {
                    return '*';
                }
                public int length() {
                    return mSource.length();
                }
                public CharSequence subSequence(int start, int end) {
                    return mSource.subSequence(start, end);
                }
            }
        });

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama   = Tname.getText().toString();
                String email  = Temail.getText().toString();
                String nim    = Tnim.getText().toString();
                String pw     = Tpw.getText().toString();
                String phone  = Tphone.getText().toString();
                String alamat = Talamat.getText().toString();
                String agama  = spinnerAgama.getSelectedItem().toString();
                String gender = spinnerGender.getSelectedItem().toString();

                String hasil = "Nama     : " + nama + "\n"
                        + "Email    : " + email + "\n"
                        + "NIM      : " + nim + "\n"
                        + "Password : " + pw + "\n"
                        + "Telepon  : " + phone + "\n"
                        + "Alamat   : " + alamat + "\n"
                        + "Agama    : " + agama + "\n"
                        + "Gender   : " + gender;

//              Toast.makeText(RegisterActivity2.this, hasil, Toast.LENGTH_LONG).show();
                new AlertDialog.Builder(RegisterActivity2.this)
                        .setTitle("Data Registrasi")
                        .setMessage(hasil)
                        .setPositiveButton("Tutup", null)
                        .show();
            }
        });
    }
}
