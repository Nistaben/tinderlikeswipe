package com.projecttinder;

import java.util.ArrayList;
import java.util.List;

public class AppData {
    public static final List<CardItem> cards    = new ArrayList<>();
    public static final List<CardItem> liked    = new ArrayList<>();
    public static final List<CardItem> disliked = new ArrayList<>();

    static {
        cards.add(new CardItem(
                "To-Do List",
                "A simple app to add your daily tasks and cross them off once completed.",
                "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e9/Notion-logo.svg/1280px-Notion-logo.svg.png"));

        cards.add(new CardItem(
                "Water Tracker",
                "Log how much water you drink throughout the day and get notified when you hit your goal.",
                "https://play-lh.googleusercontent.com/o1EimUcLmc9bfIHMZSifKrzorD24t6zfRHoqRijZRX3tyQdFiktMKN2qSqGUl9U3usE"));

        cards.add(new CardItem(
                "Shopping List",
                "Add items before heading to the store and check them off as you shop. Works offline.",
                "https://play-lh.googleusercontent.com/yvoLa68XYXrW1wOgGD4pjhYz3nNcPG7rkKc4LG_Wkej30HiRtCWyQvkA6JbtsEyO2mA=w526-h296-rw"));

        cards.add(new CardItem(
                "Pomodoro Timer",
                "Work for 25 minutes, break for 5. A clean timer app based on the classic Pomodoro technique.",
                "https://nextnative.dev/showcase/pomodoro-app-4.png"));

        cards.add(new CardItem(
                "Step Counter",
                "Count your daily steps using the phone's sensor and view your weekly progress chart.",
                "https://play-lh.googleusercontent.com/U9tq0k-76KWtmA_r5ynO6orPD05zsJZmklRMk0i_A7bxWe9IHUfPR_McQqyYot77_Vk=w526-h296-rw"));

        cards.add(new CardItem(
                "Notepad",
                "A minimal note-taking app. Write a title and some text, save it, read it whenever you want.",
                "https://cdn.ndtv.com/tech/images/Google%20Keep%20Logo.png"));

        cards.add(new CardItem(
                "Sleep Tracker",
                "Log what time you go to bed and wake up each night, and see your weekly sleep average.",
                "https://preview.redd.it/sleepcraft-sleep-tracking-app-with-individual-scores-for-v0-ufx414ou1ofg1.png?width=640&crop=smart&auto=webp&s=bf7efdacdd06b1cddc5ca1c000c28bee87efedbe"));

        cards.add(new CardItem(
                "Budget Tracker",
                "Enter your daily expenses by category and see a monthly summary of your spending.",
                "https://play-lh.googleusercontent.com/do9W5YvinBiYFtrYnbZNKySrlNbDzSlHopUeQ2egYmYEvFGuW1RQWTQdj30m27n9gg=w526-h296-rw"));

        cards.add(new CardItem(
                "Habit Tracker",
                "Set habits you want to build, check them off each day, and keep your streak alive.",
                "https://www.habitkit.app/screens/screen_9.png"));

        cards.add(new CardItem(
                "Random Picker",
                "Can't decide? Enter your options, press the button, and let the app choose for you.",
                "https://play-lh.googleusercontent.com/gfF4tsqmY-PFGmmlq4eJ869M7zccUqXsOOLt6X_qxYoUMh8sdJj_7ISRbRF_NeSVDiOZLApjyV7B-m66KFrK"));
    }
}
