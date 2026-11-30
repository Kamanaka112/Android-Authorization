package com.example.myapplication;

import android.os.Bundle;
import android.view.MotionEvent;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private float startX;
    private float startY;
    private boolean isRegistration = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showLogin();
    }

    private void showLogin() {
        isRegistration = false;
        setContentView(R.layout.activity_main);
    }

    private void showRegistration() {
        isRegistration = true;
        setContentView(R.layout.regin);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {

        switch (event.getAction()) {

            case MotionEvent.ACTION_DOWN:
                startX = event.getX();
                startY = event.getY();
                break;

            case MotionEvent.ACTION_UP:
                float differenceX = event.getX() - startX;
                float differenceY = event.getY() - startY;

                if (Math.abs(differenceX) > 120 &&
                        Math.abs(differenceX) > Math.abs(differenceY)) {

                    if (differenceX < 0 && !isRegistration) {
                        showRegistration();
                        return true;
                    }

                    if (differenceX > 0 && isRegistration) {
                        showLogin();
                        return true;
                    }
                }
                break;
        }

        return super.dispatchTouchEvent(event);
    }
}