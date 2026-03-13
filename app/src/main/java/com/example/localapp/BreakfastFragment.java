package com.example.localapp;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.text.NumberFormat;

public class BreakfastFragment extends Fragment {
    Button backBtn;
    TextView timerFrying;
    ImageButton playBtn, pauseBtn, reverseBtn;
    boolean timerRunning = false;
    private final long startTimeInMillis = 180000;
    private long timeLeftInMillis = startTimeInMillis;
    private CountDownTimer timer;
    MediaPlayer mPlayer;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_breakfast, container, false);
        backBtn = view.findViewById(R.id.btn_back);
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requireActivity().getOnBackPressedDispatcher().onBackPressed();
            }
        });
        mPlayer = MediaPlayer.create(requireContext(), R.raw.time_control);
        timerFrying = view.findViewById(R.id.timer_frying);

        playBtn = view.findViewById(R.id.start_btn);
        pauseBtn = view.findViewById(R.id.pause_btn);
        reverseBtn = view.findViewById(R.id.reverse_btn);

        playBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!timerRunning) {
                    startTimer();
                }
            }
        });

        pauseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (timer != null) {
                    timer.cancel();
                }
                timerRunning = false;
            }
        });

        reverseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (timer != null) {
                    timer.cancel();
                }
                timerRunning = false;
                timerFrying.setText("03:00");
                timeLeftInMillis = 180000;
            }
        });
        return view;
    }
    private void startTimer() {
        timer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                if (timeLeftInMillis <= 60000) {
                    timerFrying.setTextColor(Color.RED);
                } else {
                    timerFrying.setTextColor(Color.BLACK);
                }
                NumberFormat f = new DecimalFormat("00");
                long min = (millisUntilFinished / 60000) % 60;
                long sec = (millisUntilFinished / 1000) % 60;
                timerFrying.setText(f.format(min) + ":" + f.format(sec));
            }
            @Override
            public void onFinish() {
                mPlayer.start();
                timerRunning = false;
                timerFrying.setText("00:00");
                timeLeftInMillis = 180000;
                timerFrying.setTextColor(Color.BLACK);
            }
        }.start();
        timerRunning = true;
    }
}