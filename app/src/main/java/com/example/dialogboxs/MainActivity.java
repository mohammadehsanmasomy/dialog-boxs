package com.example.dialogboxs;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.TimePicker;
import android.widget.TextView;
import android.widget.DatePicker;
import android.widget.NumberPicker;
import android.widget.Button;
import android.view.View;

import java.util.Calendar;


public class MainActivity extends AppCompatActivity {

    TextView textViewresultd;
    TextView textViewresultt;
    TextView textViewresultn;

    Button btnDatePicker, btnTimePicker, btnNumberPicker;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        textViewresultd = findViewById(R.id.textViewResultd);
        textViewresultt = findViewById(R.id.textViewResultt);
        textViewresultn = findViewById(R.id.textViewResultn);
        btnDatePicker = findViewById(R.id.btnDatePicker);
        btnTimePicker = findViewById(R.id.btnTimePicker);
        btnNumberPicker = findViewById(R.id.btnNumberPicker);

        btnDatePicker.setOnClickListener(v -> {
            final Calendar calendar =Calendar.getInstance();

            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day= calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    MainActivity.this,
                    (DatePicker view, int year1, int month1, int dayOfMonth) -> {
                        String date = dayOfMonth + "/" + (month1 + 1) + "/" + year1;
                        textViewresultd.setText(date);

                    },
                    year,
                    month,
                    day
            );
            datePickerDialog.show();
        });
        btnTimePicker.setOnClickListener(v -> {
            final Calendar calendar =Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    MainActivity.this,
                    (TimePicker view, int hourOfDay, int minute1) -> {
                        String time = String.format("%02d:%02d",hourOfDay,minute1);
                        textViewresultt.setText("زمان انتخاب شده:"+time);
                    },
                    hour,
                    minute,
                    true
            );
            timePickerDialog.show();
        });

        btnNumberPicker.setOnClickListener(v -> showNumberPickerDialog());

    }
    private void showNumberPickerDialog(){
        final Dialog dialog = new Dialog(MainActivity.this);
        dialog.setContentView(R.layout.dialog_number_picker);

        NumberPicker numberPicker = dialog.findViewById(R.id.numberPicker);
        Button ok = dialog.findViewById(R.id.okButton);
        Button cancel = dialog.findViewById(R.id.cancelButton);

        numberPicker.setMinValue(0);
        numberPicker.setMaxValue(100);
        numberPicker.setWrapSelectorWheel(true);
        ok.setOnClickListener(v -> {
            int value = numberPicker.getValue();
            textViewresultn.setText("عدد انتخاب شده:"+value);
            dialog.dismiss();
        });
cancel.setOnClickListener(v -> dialog.dismiss());
dialog.show();
    }
}