package com.example.offline3dapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import java.io.File;

public class ModelViewerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Temporary UI so activity stays alive
       TextView tv = new TextView(this);
        tv.setPadding(40, 40, 40, 40);
        setContentView(tv);

        // Get path from intent
        String modelPath = getIntent().getStringExtra("model_path");

        if (modelPath == null) {
            Toast.makeText(this, "Model path missing", Toast.LENGTH_LONG).show();
            tv.setText("Error: Model path missing");
            return;
        }

        File file = new File(modelPath);
        if (!file.exists()) {
            Toast.makeText(this, "3D file not found:\n" + modelPath, Toast.LENGTH_LONG).show();
            tv.setText("Error: 3D file not found");
            return;
        }

        Uri uri = FileProvider.getUriForFile(
                this,
                getPackageName() + ".provider",
                file
        );

        Intent viewIntent = new Intent(Intent.ACTION_VIEW);
        viewIntent.setDataAndType(uri, "model/gltf-binary");
        viewIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

        try {
            startActivity(Intent.createChooser(viewIntent, "Open 3D Model"));
        } catch (Exception e) {
            Toast.makeText(this,
                    "No 3D viewer installed on this device.\nPlease install XR Viewer or another 3D viewer.",
                    Toast.LENGTH_LONG).show();
            tv.setText("No 3D viewer installed.\nPlease install XR Viewer or another 3D viewer.");
        }
    }
}
