package com.example.localapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

import java.util.Locale;

public class LunchFragment extends Fragment {
    Button backBtn;
    MediaPlayer mediaP;
    ImageButton playBtn, pauseBtn, stopBtn;
    VideoView videoPlayer;
    Context context;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_lunch, container, false);
        backBtn = view.findViewById(R.id.btn_back);
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requireActivity().getOnBackPressedDispatcher().onBackPressed();
            }
        });
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(requireContext());
        String lang = prefs.getString("Locale.Helper.Selected.Language", "en");

        videoPlayer = view.findViewById(R.id.videoPlayer);
        Uri myVideoUri = Uri.parse("android.resource://" + requireContext().getPackageName() + "/" + R.raw.fettuchini_video);
        videoPlayer.setVideoURI(myVideoUri);
        MediaController mediaController = new MediaController(requireContext());
        videoPlayer.setMediaController(mediaController);
        mediaController.setMediaPlayer(videoPlayer);

        playBtn = view.findViewById(R.id.btn_play);
        pauseBtn = view.findViewById(R.id.btn_pause);
        stopBtn = view.findViewById(R.id.btn_stop);

        pauseBtn.setEnabled(false);
        stopBtn.setEnabled(false);


        int audioResId;
        if (lang.equals("ru")) {
            audioResId = R.raw.fettuchini_ru;
        } else if (lang.equals("it")) {
            audioResId = R.raw.fettuchini_it;
        } else {
            audioResId = R.raw.fettuchini_kor;
        }
        mediaP = MediaPlayer.create(requireContext(), audioResId);

        mediaP.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {
                stopPlay();
            }
        });
        playBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                play();
            }
        });

        pauseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pause();
            }
        });

        stopBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stop();
            }
        });
        return view;
    }
    private void stopPlay() {
        mediaP.stop();
        pauseBtn.setEnabled(false);
        stopBtn.setEnabled(false);
        try {
            mediaP.prepare();
            mediaP.seekTo(0);
            playBtn.setEnabled(true);
        } catch (Throwable t) {
            Toast.makeText(requireContext(), t.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public void play() {
        mediaP.start();
        playBtn.setEnabled(false);
        pauseBtn.setEnabled(true);
        stopBtn.setEnabled(true);
    }

    public void pause() {
        mediaP.pause();
        playBtn.setEnabled(true);
        pauseBtn.setEnabled(false);
        stopBtn.setEnabled(true);
    }

    public void stop() {
        stopPlay();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaP.isPlaying()) {
            stopPlay();
        }
    }
}