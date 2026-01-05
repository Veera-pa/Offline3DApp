package com.example.offline3dapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.offline3d.database.AppDatabase;
import com.example.offline3d.database.ModelEntity;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public class AddModelActivity extends AppCompatActivity {

    private static final int PICK_GLB = 101;

    EditText etName;
    Button btnPick, btnSave;

    Uri selectedUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_model);

        etName = findViewById(R.id.etModelName);
        btnPick = findViewById(R.id.btnPickGlb);
        btnSave = findViewById(R.id.btnSaveModel);

        // Pick GLB file
        btnPick.setOnClickListener(v -> pickGlbFile());

        // Save model directly, no permission needed
        btnSave.setOnClickListener(v -> saveModel());
    }

    private void pickGlbFile() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("*/*"); // allow all files, user can select GLB
        startActivityForResult(intent, PICK_GLB);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_GLB && resultCode == RESULT_OK && data != null) {
            selectedUri = data.getData();
            Toast.makeText(this, "GLB selected", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveModel() {
        String name = etName.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter model name", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedUri == null) {
            Toast.makeText(this, "Please select a GLB file", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // App-specific folder, no permission needed
            File folder = new File(getExternalFilesDir(null), "Offline3DApp");
            if (!folder.exists()) folder.mkdirs();

            // Destination file
            File destFile = new File(folder, name + ".glb");

            // Copy GLB file from selected URI to app folder
            InputStream in = getContentResolver().openInputStream(selectedUri);
            OutputStream out = new FileOutputStream(destFile);

            byte[] buffer = new byte[1024];
            int len;
            while ((len = in.read(buffer)) > 0) {
                out.write(buffer, 0, len);
            }
            in.close();
            out.close();

            // Save full path in database
            String fullPath = destFile.getAbsolutePath();
            AppDatabase.getInstance(this)
                    .modelDao()
                    .insertModel(new ModelEntity(name, fullPath));

            Toast.makeText(this,
                    "Model saved OFFLINE at:\n" + fullPath,
                    Toast.LENGTH_LONG).show();

            // Send back result to update RecyclerView if needed
            Intent resultIntent = new Intent();
            resultIntent.putExtra("new_model_name", name);
            resultIntent.putExtra("new_model_path", fullPath);
            setResult(RESULT_OK, resultIntent);

            finish();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error saving model: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
        }
    }
}
