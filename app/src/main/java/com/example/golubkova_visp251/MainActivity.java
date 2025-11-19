package com.example.golubkova_visp251;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    private EditText searchEditText;
    private Button btnProfile;
    private Button btnRepairPC, btnRepairLaptop, btnInstallOS, btnVirusClean;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов
        searchEditText = findViewById(R.id.searchEditText);
        btnProfile = findViewById(R.id.btnProfile);
        btnRepairPC = findViewById(R.id.btnRepairPC);
        btnRepairLaptop = findViewById(R.id.btnRepairLaptop);
        btnInstallOS = findViewById(R.id.btnInstallOS);
        btnVirusClean = findViewById(R.id.btnVirusClean);

        // Обработчик клика для кнопки "Профиль"
        btnProfile.setOnClickListener(v -> openProfileActivity());

        // Обработчики кликов для кнопок
        btnRepairPC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openCreateRequestActivity("Ремонт компьютера");
            }
        });

        btnRepairLaptop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openCreateRequestActivity("Ремонт ноутбука");
            }
        });

        btnInstallOS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openCreateRequestActivity("Установка ОС");
            }
        });

        btnVirusClean.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openCreateRequestActivity("Чистка от вирусов");
            }
        });

        // Фильтрация услуг по полю поиска
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase();

                // Скрываем все кнопки
                btnRepairPC.setVisibility(View.GONE);
                btnRepairLaptop.setVisibility(View.GONE);
                btnInstallOS.setVisibility(View.GONE);
                btnVirusClean.setVisibility(View.GONE);

                // Показываем только те, которые соответствуют запросу
                if ("ремонт компьютера".contains(query)) {
                    btnRepairPC.setVisibility(View.VISIBLE);
                }
                if ("ремонт ноутбука".contains(query)) {
                    btnRepairLaptop.setVisibility(View.VISIBLE);
                }
                if ("установка ос".contains(query)) {
                    btnInstallOS.setVisibility(View.VISIBLE);
                }
                if ("чистка от вирусов".contains(query)) {
                    btnVirusClean.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void openCreateRequestActivity(String serviceType) {
        Intent intent = new Intent(MainActivity.this, CreateRequestActivity.class);
        intent.putExtra("SERVICE_TYPE", serviceType);
        startActivity(intent);
    }

    private void openProfileActivity() {
        Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
        startActivity(intent);
    }
}