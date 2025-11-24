package com.example.myfristapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        SharedPreferences sharedPreferences = getSharedPreferences("user_info", MODE_PRIVATE);
        String username = sharedPreferences.getString("username", "默认用户名");
        String signature = sharedPreferences.getString("signature", "当前用户还没有签名");

        TextView tvUsername = findViewById(R.id.tv_username);
        TextView tvSignature = findViewById(R.id.tv_signature);

        tvUsername.setText(username);
        tvSignature.setText(signature);
        View itemProfileInfo = findViewById(R.id.item_profile_info);
        View itemMyLike = findViewById(R.id.item_mylike);
        View itemScanHistory = findViewById(R.id.item_scanhistory);
        View itemSettings = findViewById(R.id.item_settings);
        View itemAnboutUs = findViewById(R.id.item_aboutus);
        View itemFeedBack = findViewById(R.id.item_feedback);
        itemProfileInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "点击了个人信息", Toast.LENGTH_SHORT).show();
            }
        });
        itemMyLike.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(ProfileActivity.this, "点击了我的收藏", Toast.LENGTH_SHORT).show();

            }
        });
        itemScanHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(ProfileActivity.this, "点击了浏览历史", Toast.LENGTH_SHORT).show();

            }
        });
        itemSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(ProfileActivity.this, "点击了设置", Toast.LENGTH_SHORT).show();

            }
        });
        itemAnboutUs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(ProfileActivity.this, "点击了关于我们", Toast.LENGTH_SHORT).show();

            }
        });
        itemFeedBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(ProfileActivity.this, "点击了意见反馈", Toast.LENGTH_SHORT).show();

            }
        });


    }
}