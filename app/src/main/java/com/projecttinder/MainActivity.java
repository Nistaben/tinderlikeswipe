package com.projecttinder;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.bumptech.glide.Glide;

public class MainActivity extends AppCompatActivity {

    FrameLayout cardContainer;
    TextView tvEmpty;
    boolean isSwiping = false;
    int ADD_CARD = 2;

    float touchStartX = 0;
    float swipeThreshold = 300;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cardContainer = findViewById(R.id.cardContainer);
        tvEmpty = findViewById(R.id.tvEmpty);

        findViewById(R.id.btnAdd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddActivity.class);
                startActivityForResult(intent, ADD_CARD);
            }
        });

        findViewById(R.id.btnDislike).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, DislikeListActivity.class));
            }
        });

        findViewById(R.id.btnLike).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, LikeListActivity.class));
            }
        });

        findViewById(R.id.btnSettings).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, SettingsActivity.class));
            }
        });

        refreshCards();
        hideNavBar();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            hideNavBar();
        }
    }

    void hideNavBar() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN
                | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == ADD_CARD && resultCode == RESULT_OK && data != null) {
            String name = data.getStringExtra("name");
            String desc = data.getStringExtra("description");
            String uri  = data.getStringExtra("imageUri");
            AppData.cards.add(0, new CardItem(name, desc, uri));
            refreshCards();
        }
    }

    void refreshCards() {
        isSwiping = false;
        cardContainer.removeAllViews();

        if (AppData.cards.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            cardContainer.setVisibility(View.GONE);
            return;
        }

        tvEmpty.setVisibility(View.GONE);
        cardContainer.setVisibility(View.VISIBLE);

        int count = AppData.cards.size();
        if (count > 3) {
            count = 3;
        }

        for (int i = count - 1; i >= 0; i--) {
            boolean isTop = (i == 0);
            View card = buildCard(AppData.cards.get(i), isTop);

            if (i == 1) {
                card.setScaleX(0.96f);
                card.setScaleY(0.96f);
                card.setTranslationY(18f);
            }
            if (i == 2) {
                card.setScaleX(0.92f);
                card.setScaleY(0.92f);
                card.setTranslationY(36f);
            }

            cardContainer.addView(card);
        }
    }

    View buildCard(CardItem item, boolean isTop) {
        View card = LayoutInflater.from(this)
                .inflate(R.layout.item_swipe_card, cardContainer, false);

        ImageView img   = card.findViewById(R.id.imgCard);
        TextView tvName = card.findViewById(R.id.tvName);
        TextView tvDesc = card.findViewById(R.id.tvDescription);
        TextView tvInit = card.findViewById(R.id.tvInitial);

        tvName.setText(item.name);
        tvDesc.setText(item.description);

        if (item.imageUri != null && !item.imageUri.isEmpty()) {
            img.setVisibility(View.VISIBLE);
            tvInit.setVisibility(View.GONE);
            if (item.imageUri.startsWith("http")) {
                Glide.with(this).load(item.imageUri).centerCrop().into(img);
            } else {
                Glide.with(this).load(Uri.parse(item.imageUri)).centerCrop().into(img);
            }
        } else {
            img.setVisibility(View.GONE);
            tvInit.setVisibility(View.VISIBLE);
            String firstLetter = String.valueOf(item.name.charAt(0));
            tvInit.setText(firstLetter.toUpperCase());
        }

        if (isTop) {
            setupSwipe(card, item);
        }

        return card;
    }

    void setupSwipe(View card, CardItem item) {
        TextView tvLike = card.findViewById(R.id.tvLike);
        TextView tvNope = card.findViewById(R.id.tvNope);

        card.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {

                if (isSwiping) {
                    return false;
                }

                if (event.getAction() == MotionEvent.ACTION_DOWN) {
                    touchStartX = event.getRawX();
                    return true;
                }

                if (event.getAction() == MotionEvent.ACTION_MOVE) {
                    float movedX = event.getRawX() - touchStartX;
                    card.setTranslationX(movedX);

                    if (movedX > 0) {
                        tvLike.setAlpha(movedX / swipeThreshold);
                        tvNope.setAlpha(0f);
                    } else {
                        tvNope.setAlpha(-movedX / swipeThreshold);
                        tvLike.setAlpha(0f);
                    }

                    return true;
                }

                if (event.getAction() == MotionEvent.ACTION_UP) {
                    float currentX = card.getTranslationX();

                    if (currentX > swipeThreshold) {
                        isSwiping = true;
                        swipeRight(card, item);
                    } else if (currentX < -swipeThreshold) {
                        isSwiping = true;
                        swipeLeft(card, item);
                    } else {
                        card.animate().translationX(0).setDuration(200).start();
                        tvLike.setAlpha(0f);
                        tvNope.setAlpha(0f);
                    }

                    return true;
                }

                return false;
            }
        });
    }

    void swipeRight(View card, CardItem item) {
        card.animate()
                .translationX(2000)
                .alpha(0f)
                .setDuration(300)
                .withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        AppData.liked.add(item);
                        AppData.cards.remove(item);
                        refreshCards();
                    }
                })
                .start();
    }

    void swipeLeft(View card, CardItem item) {
        card.animate()
                .translationX(-2000)
                .alpha(0f)
                .setDuration(300)
                .withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        AppData.disliked.add(item);
                        AppData.cards.remove(item);
                        refreshCards();
                    }
                })
                .start();
    }
}
