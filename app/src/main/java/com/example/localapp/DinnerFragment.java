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
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.text.NumberFormat;

public class DinnerFragment extends Fragment {
    Button backBtn;
    TextView boilTime, bubleTime;
    ImageButton boilPlayBtn, boilPauseBtn, boilReverseBtn,
    bublePlayBtn, bublePauseBtn, bubleReverseBtn;
    EditText editTimer;
    boolean boilTimerRunning, bubleTimerRunning = false;
    private final long boilStartTimeInMillis = 420000;
    private final long bubleStartTimeInMillis = 270000;
    private long boilTimeLeftInMillis = boilStartTimeInMillis;
    private long bubleTimeLeftInMillis;
    private CountDownTimer boilTimer;
    private CountDownTimer bubleTimer;
    MediaPlayer boilMediaPlayer;
    MediaPlayer bubleMediaPlayer;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dinner, container, false);
        backBtn = view.findViewById(R.id.btn_back);
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requireActivity().getOnBackPressedDispatcher().onBackPressed();
            }
        });
        bubleMediaPlayer = MediaPlayer.create(getContext(), R.raw.timer_bell_m1tycbno);
        boilMediaPlayer = MediaPlayer.create(getContext(), R.raw.z_uki_dlya_ideozuk_gonga);

        editTimer = view.findViewById(R.id.timer_bubleinput);
        boilTime = view.findViewById(R.id.timer_boiling);
        bubleTime = view.findViewById(R.id.timer_buble);

        boilPlayBtn = view.findViewById(R.id.start_btn);
        boilPauseBtn = view.findViewById(R.id.pause_btn);
        boilReverseBtn = view.findViewById(R.id.reverse_btn);

        bublePlayBtn = view.findViewById(R.id.start_b_btn);
        bublePauseBtn = view.findViewById(R.id.pause_b_btn);
        bubleReverseBtn = view.findViewById(R.id.reverse_b_btn);

        boilPlayBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!boilTimerRunning) {
                    startBoilTimer();
                }
            }
        });
        boilPauseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boilTimer != null) {
                    boilTimer.cancel();
                }
                boilTimerRunning = false;
            }
        });

        boilReverseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boilTimer != null) {
                    boilTimer.cancel();
                }
                boilTimerRunning = false;
                boilTime.setText("07:00");
                boilTimeLeftInMillis = boilStartTimeInMillis;
            }
        });

        bublePlayBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!bubleTimerRunning) {
                    String input = editTimer.getText().toString();
                    if (input.isEmpty()) {
                        bubleTimeLeftInMillis = bubleStartTimeInMillis;
                    } else {
                        try {
                            if (input.contains(":")) {
                                String[] parts = input.split(":");
                                if (parts.length == 0) {
                                    bubleTimeLeftInMillis = bubleStartTimeInMillis;
                                } else {
                                    long minutes = parts[0].isEmpty() ? 0 : Long.parseLong(parts[0]);
                                    long seconds = (parts.length > 1 && !parts[1].isEmpty()) ? Long.parseLong(parts[1]) : 0;
                                    bubleTimeLeftInMillis = (minutes * 60 + seconds) * 1000;
                                }
                            } else {
                                bubleTimeLeftInMillis = Long.parseLong(input) * 60000;
                            }
                        } catch (NumberFormatException e) {
                            bubleTimeLeftInMillis = bubleStartTimeInMillis;
                        }
                    }
                    startBubleTimer();
                }
            }
        });

        bublePauseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (bubleTimer != null) {
                    bubleTimer.cancel();
                }
                bubleTimerRunning = false;
            }
        });

        bubleReverseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (bubleTimer != null) {
                    bubleTimer.cancel();
                }
                bubleTimerRunning = false;
                bubleTime.setText("04:30");
                bubleTimeLeftInMillis = bubleStartTimeInMillis;
            }
        });

        return view;
    }

    private void startBoilTimer() {
        boilTimer = new CountDownTimer(boilTimeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                boilTimeLeftInMillis = millisUntilFinished;
                if (boilTimeLeftInMillis <= 60000) {
                    boilTime.setTextColor(Color.RED);
                } else {
                    boilTime.setTextColor(Color.BLACK);
                }
                NumberFormat f = new DecimalFormat("00");
                long min = (millisUntilFinished / 60000) % 60;
                long sec = (millisUntilFinished / 1000) % 60;
                boilTime.setText(f.format(min) + ":" + f.format(sec));
            }

            @Override
            public void onFinish() {
                boilMediaPlayer.start();
                boilTimerRunning = false;
                boilTime.setText("00:00");
                boilTimeLeftInMillis = boilStartTimeInMillis;
                boilTime.setTextColor(Color.BLACK);
            }
        }.start();
        boilTimerRunning = true;
    }

    private void startBubleTimer() {
        bubleTimer = new CountDownTimer(bubleTimeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                bubleTimeLeftInMillis = millisUntilFinished;
                if (bubleTimeLeftInMillis <= 60000) {
                    bubleTime.setTextColor(Color.RED);
                } else {
                    bubleTime.setTextColor(Color.BLACK);
                }
                NumberFormat f = new DecimalFormat("00");
                long min = (millisUntilFinished / 60000) % 60;
                long sec = (millisUntilFinished / 1000) % 60;
                bubleTime.setText(f.format(min) + ":" + f.format(sec));
            }

            @Override
            public void onFinish() {
                bubleMediaPlayer.start();
                bubleTimerRunning = false;
                bubleTime.setText("00:00");
                bubleTimeLeftInMillis = bubleStartTimeInMillis;
                bubleTime.setTextColor(Color.BLACK);
            }
        }.start();
        bubleTimerRunning = true;
    }
}