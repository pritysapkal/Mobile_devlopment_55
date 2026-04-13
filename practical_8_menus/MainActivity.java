package com.example.practical_8_menus;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    TextView tvStudent;
    MaterialButton btnPopup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Views
        tvStudent = findViewById(R.id.tvStudent);
        btnPopup = findViewById(R.id.btnPopup);

        // Register context menu for TextView
        registerForContextMenu(tvStudent);

        // Popup menu functionality
        btnPopup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popupMenu = new PopupMenu(MainActivity.this, btnPopup);
                popupMenu.getMenuInflater().inflate(R.menu.popup_menu, popupMenu.getMenu());
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        int id = item.getItemId();
                        if (id == R.id.pop_view_details) {
                            Toast.makeText(MainActivity.this, "Opening detailed profile...", Toast.LENGTH_SHORT).show();
                        } else if (id == R.id.pop_send_message) {
                            Toast.makeText(MainActivity.this, "Opening message composer...", Toast.LENGTH_SHORT).show();
                        } else if (id == R.id.pop_report) {
                            Toast.makeText(MainActivity.this, "Issue reported to administration", Toast.LENGTH_SHORT).show();
                        }
                        return true;
                    }
                });
                popupMenu.show();
            }
        });
    }

    // --- Options Menu Implementation ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_search) {
            Toast.makeText(this, "Search initiated", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.menu_settings) {
            Toast.makeText(this, "Opening Settings...", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.menu_help) {
            Toast.makeText(this, "Help center loading...", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.menu_about) {
            Toast.makeText(this, "Practical 8: Menus Demo v1.0", Toast.LENGTH_LONG).show();
        }
        return super.onOptionsItemSelected(item);
    }

    // --- Context Menu Implementation ---
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        // Only show context menu if long pressed on tvStudent
        if (v.getId() == R.id.tvStudent) {
            menu.setHeaderTitle("Select Action");
            MenuInflater inflater = getMenuInflater();
            inflater.inflate(R.menu.context_menu, menu);
        }
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.ctx_edit) {
            Toast.makeText(this, "Editing name mode active", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.ctx_copy) {
            Toast.makeText(this, "Student ID copied to clipboard", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.ctx_share) {
            Toast.makeText(this, "Sharing profile via external app...", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.ctx_delete) {
            Toast.makeText(this, "Deletion requires admin access", Toast.LENGTH_SHORT).show();
        }
        return super.onContextItemSelected(item);
    }
}