package com.example.threefragmentactivity;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
public class MainActivity extends AppCompatActivity {
    private Button btnFragment1, btnFragment2, btnFragment3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnFragment1 = findViewById(R.id.btnFragment1);
        btnFragment2 = findViewById(R.id.btnFragment2);
        btnFragment3 = findViewById(R.id.btnFragment3);
        loadFragment(new Fragment1());
btnFragment1.setOnClickListener(v -> loadFragment(new Fragment1()));
        btnFragment2.setOnClickListener(v -> loadFragment(new Fragment2()));
        btnFragment3.setOnClickListener(v -> loadFragment(new Fragment3()));
    }
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
