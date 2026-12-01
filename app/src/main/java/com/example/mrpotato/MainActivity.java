package com.example.mrpotato;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;

/** Layar tunggal yang menyinkronkan pilihan bagian tubuh dan gambar MrPotato. */
public class MainActivity extends Activity {
    private static final String TAG = "MrPotato";
    private static final String KEY_CHECKS = "part_checks";
    private static final int[] IMAGE_IDS = {R.id.imgHat, R.id.imgNose, R.id.imgArms, R.id.imgEyes, R.id.imgGlasses, R.id.imgEyebrows, R.id.imgEars, R.id.imgMouth, R.id.imgMustache, R.id.imgShoes};
    private static final int[] CHECK_IDS = {R.id.cbHat, R.id.cbNose, R.id.cbArms, R.id.cbEyes, R.id.cbGlasses, R.id.cbEyebrows, R.id.cbEars, R.id.cbMouth, R.id.cbMustache, R.id.cbShoes};
    private static final int[] LABEL_IDS = {R.string.part_hat, R.string.part_nose, R.string.part_arms, R.string.part_eyes, R.string.part_glasses, R.string.part_eyebrows, R.string.part_ears, R.string.part_mouth, R.string.part_mustache, R.string.part_shoes};
    private final ImageView[] images = new ImageView[IMAGE_IDS.length];
    private final CheckBox[] checks = new CheckBox[CHECK_IDS.length];
    private boolean batchChange;
    private Toast activeToast;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate");
        boolean[] saved = savedInstanceState == null ? null : savedInstanceState.getBooleanArray(KEY_CHECKS);
        // Ambil referensi view, termasuk badan dan foto yang selalu tampil.
        ImageView body = findViewById(R.id.imgBody);
        ImageView profile = findViewById(R.id.imgProfil);
        body.setVisibility(View.VISIBLE);
        profile.setVisibility(View.VISIBLE);
        for (int i = 0; i < CHECK_IDS.length; i++) {
            final int index = i;
            images[i] = findViewById(IMAGE_IDS[i]);
            checks[i] = findViewById(CHECK_IDS[i]);
            boolean checked = saved == null || saved.length != CHECK_IDS.length || saved[i];
            checks[i].setChecked(checked);
            images[i].setVisibility(checked ? View.VISIBLE : View.INVISIBLE);
            // Listener yang sama dipakai untuk semua bagian tubuh.
            checks[i].setOnCheckedChangeListener((button, isChecked) -> updatePart(index, isChecked));
        }
        findViewById(R.id.btnShowAll).setOnClickListener(v -> setAll(true));
        findViewById(R.id.btnHideAll).setOnClickListener(v -> setAll(false));
    }

    private void updatePart(int index, boolean checked) {
        images[index].setVisibility(checked ? View.VISIBLE : View.INVISIBLE);
        String label = getString(LABEL_IDS[index]);
        String message = getString(checked ? R.string.toast_show : R.string.toast_hide, label);
        Log.d(TAG, label + " checked=" + checked + " visibility=" + (checked ? "VISIBLE" : "INVISIBLE"));
        if (!batchChange) showMessage(message);
    }

    private void setAll(boolean checked) {
        batchChange = true;
        try {
            for (CheckBox check : checks) check.setChecked(checked);
        } finally { batchChange = false; }
        showMessage(getString(checked ? R.string.toast_all_show : R.string.toast_all_hide));
        Log.d(TAG, "setAll checked=" + checked);
    }

    private void showMessage(String message) {
        if (activeToast != null) activeToast.cancel();
        activeToast = Toast.makeText(this, message, Toast.LENGTH_SHORT);
        activeToast.show();
    }

    @Override protected void onSaveInstanceState(Bundle outState) {
        boolean[] states = new boolean[checks.length];
        for (int i = 0; i < checks.length; i++) states[i] = checks[i].isChecked();
        outState.putBooleanArray(KEY_CHECKS, states);
        super.onSaveInstanceState(outState);
        Log.d(TAG, "onSaveInstanceState");
    }
    // Log siklus hidup untuk pengujian di Logcat.
    @Override protected void onStart() { super.onStart(); Log.d(TAG, "onStart"); }
    @Override protected void onResume() { super.onResume(); Log.d(TAG, "onResume"); }
    @Override protected void onPause() { super.onPause(); Log.d(TAG, "onPause"); }
    @Override protected void onStop() { super.onStop(); Log.d(TAG, "onStop"); }
    @Override protected void onRestart() { super.onRestart(); Log.d(TAG, "onRestart"); }
    @Override protected void onDestroy() {
        if (activeToast != null) activeToast.cancel();
        Log.d(TAG, "onDestroy");
        super.onDestroy();
    }
}
