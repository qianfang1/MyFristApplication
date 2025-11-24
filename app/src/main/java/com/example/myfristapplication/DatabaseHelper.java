package com.example.myfristapplication;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // 数据库名称
    private static final String DATABASE_NAME = "user_db";
    // 数据库版本号
    private static final int DATABASE_VERSION = 1;
    // 用户表名
    private static final String TABLE_USERS = "users";
    // 用户表的列
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";

    // 创建表的SQL语句
    private static final String TABLE_CREATE =
            "CREATE TABLE " + TABLE_USERS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_USERNAME + " TEXT NOT NULL, " +
                    COLUMN_PASSWORD + " TEXT NOT NULL);";

    // 构造函数，传递上下文、数据库名称和版本
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // 创建用户表
        db.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // 如果数据库版本升级，删除旧表并重新创建
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // 添加新用户
    public void addUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("INSERT INTO " + TABLE_USERS + " (" +
                COLUMN_USERNAME + ", " +
                COLUMN_PASSWORD + ") VALUES ('" + username + "', '" + password + "');");
        db.close();
    }

    // 校验用户名和密码
    public boolean validateUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " +
                COLUMN_USERNAME + "=? AND " + COLUMN_PASSWORD + "=?", new String[]{username, password});

        boolean isValid = false;
        if (cursor != null && cursor.getCount() > 0) {
            isValid = true;
            cursor.close();
        }
        db.close();
        return isValid;
    }

    // 添加默认用户（仅在首次运行时调用）
    public void addDefaultUser() {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS, null);

        // 如果数据库中没有用户数据，则插入默认用户
        if (cursor.getCount() == 0) {
            db.execSQL("INSERT INTO " + TABLE_USERS + " (" +
                    COLUMN_USERNAME + ", " +
                    COLUMN_PASSWORD + ") VALUES ('admin', '123456');");
        }
        cursor.close();
        db.close();
    }
}
