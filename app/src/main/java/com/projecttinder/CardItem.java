package com.projecttinder;

// Bir kartın verilerini tutan basit sınıf
public class CardItem {
    public String name;        // Kart başlığı
    public String description; // Kart açıklaması
    public String imageUri;    // Resim yolu (null olabilir)

    public CardItem(String name, String description, String imageUri) {
        this.name = name;
        this.description = description;
        this.imageUri = imageUri;
    }
}
