package com.example.myfristapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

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


        EditText etUsername = findViewById(R.id.et_username);
        EditText etPassword = findViewById(R.id.et_password);
        Button btnLogin = findViewById(R.id.btn_login);
        Button btnWechat = findViewById(R.id.btn_wechat);
        Button btnApple = findViewById(R.id.btn_apple);


        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString();
                String password = etPassword.getText().toString();
                Button btnWechat = findViewById(R.id.btn_wechat);
                Button btnApple = findViewById(R.id.btn_apple);

                btnWechat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Toast.makeText(MainActivity.this, "微信登录暂未开放", Toast.LENGTH_SHORT).show();
                    }
                });

                btnApple.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Toast.makeText(MainActivity.this, "Apple 登录暂未开放", Toast.LENGTH_SHORT).show();
                    }
                });



                Toast.makeText(MainActivity.this,"账号：" + username + ",密码" + password, Toast.LENGTH_SHORT).show();


                // 创建数据库助手
                DatabaseHelper dbHelper = new DatabaseHelper(MainActivity.this);

                // 添加默认用户
                dbHelper.addDefaultUser();
                if (dbHelper.validateUser(username, password)) {
                    // 登录成功，保存用户名和签名到 SharedPreferences
                    SharedPreferences sharedPreferences = getSharedPreferences("user_info", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("username", username);
                    editor.putString("signature", "欢迎来到信息app！");
                    editor.apply();

                    // 跳转到 ProfileActivity
                    Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                    startActivity(intent);
                } else {
                    // 登录失败，提示错误信息
                    Toast.makeText(MainActivity.this, "账号或者密码不正确", Toast.LENGTH_SHORT).show();
                }

//                if("admin".equals(username) && "123456".equals(password)){
//                    Toast.makeText(MainActivity.this,"登陆成功", Toast.LENGTH_SHORT).show();
//                    SharedPreferences sharedPreferences = getSharedPreferences("user_info", MODE_PRIVATE);
//                    SharedPreferences.Editor editor = sharedPreferences.edit();
//                    editor.putString("username", username);
//                    editor.putString("signature", "欢迎使用个人中心！"); // 默认签名
//                    editor.apply();
//
//                    Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
//                    startActivity(intent);
//
//
//                }
//                else {
//                    Toast.makeText(MainActivity.this,"账号或者密码不正确" , Toast.LENGTH_SHORT).show();
//                }


            }
        });
        btnWechat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "微信登录暂未开放", Toast.LENGTH_SHORT).show();
            }
        });

        btnApple.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Apple 登录暂未开放", Toast.LENGTH_SHORT).show();
            }
        });

        TextView tvRegister = findViewById(R.id.tv_register);

        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(MainActivity.this, "点击了立即注册", Toast.LENGTH_SHORT).show();
            }
        });





    }
}