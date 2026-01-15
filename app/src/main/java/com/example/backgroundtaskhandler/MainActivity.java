package com.example.backgroundtaskhandler;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnStartTask;
    private ProgressBar progressBar;
    private TextView tvStatus;
    private Handler handler;
    private int progressStatus = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        btnStartTask = findViewById(R.id.btnStartTask);
        progressBar = findViewById(R.id.progressBar);
        tvStatus = findViewById(R.id.tvStatus);

        // Create Handler for main thread (UI thread)
        handler = new Handler(Looper.getMainLooper());

        // Set button click listener
        btnStartTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startBackgroundTask();
            }
        });
    }

    private void startBackgroundTask() {
        // Reset progress
        progressStatus = 0;
        progressBar.setProgress(0);
        progressBar.setVisibility(View.VISIBLE);
        tvStatus.setText("Task started...");

        // Create and start background thread
        new Thread(new Runnable() {
            @Override
            public void run() {
                // Simulate long task - sleep for 5 seconds
                // Update progress bar during the task
                while (progressStatus < 100) {
                    progressStatus += 1;

                    // Update UI using Handler
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            // Update ProgressBar
                            progressBar.setProgress(progressStatus);
                            // Update TextView with current progress
                            tvStatus.setText("Progress: " + progressStatus + "%");
                        }
                    });

                    try {
                        // Sleep for 50 milliseconds (total = 5 seconds for 100%)
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                // Task completed - update UI on main thread
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        tvStatus.setText("Task Completed!");
                        progressBar.setVisibility(View.INVISIBLE);
                    }
                });
            }
        }).start();
    }
}
