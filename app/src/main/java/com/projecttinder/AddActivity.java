package com.projecttinder;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class AddActivity extends AppCompatActivity {

    ImageView imgPreview;
    TextView tvPhotoHint;
    EditText etName;
    EditText etDescription;
    Button btnPickImage;
    Button btnSave;
    Uri selectedImageUri = null;
    int PICK_IMAGE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        imgPreview    = findViewById(R.id.imgPreview);
        tvPhotoHint   = findViewById(R.id.tvPhotoHint);
        etName        = findViewById(R.id.etName);
        etDescription = findViewById(R.id.etDescription);
        btnPickImage  = findViewById(R.id.btnPickImage);
        btnSave       = findViewById(R.id.btnSave);

        btnPickImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent, PICK_IMAGE);
            }
        });

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveCard();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            selectedImageUri = data.getData();
            Glide.with(this).load(selectedImageUri).centerCrop().into(imgPreview);
            tvPhotoHint.setVisibility(View.GONE);
        }
    }

    void saveCard() {
        String name = etName.getText().toString().trim();
        String desc = etDescription.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError("Name can't be empty!");
            return;
        }
        if (desc.isEmpty()) {
            etDescription.setError("Description can't be empty!");
            return;
        }
        if (selectedImageUri == null) {
            Toast.makeText(this, "Please pick a photo!", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent result = new Intent();
        result.putExtra("name", name);
        result.putExtra("description", desc);
        result.putExtra("imageUri", selectedImageUri.toString());
        setResult(RESULT_OK, result);
        finish();
    }
}
