package com.example.demoandroid57;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import android.os.Bundle;
import android.view.MenuItem;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // tìm bottom nav
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        // hiển thị fragment mặc định
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.frame_container, new HomeFragment())
                .commit();

        // listener: dùng NavigationBarView.OnItemSelectedListener để tương thích
        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selected = null;
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    selected = new HomeFragment();
                } else if (id == R.id.nav_profile) {
                    selected = new ProfileFragment();
                } else if (id == R.id.nav_settings) {
                    selected = new SettingsFragment();
                }
                if (selected != null) {
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.frame_container, selected)
                            .commit();
                }
                return true;
            }
        });
    }
}
