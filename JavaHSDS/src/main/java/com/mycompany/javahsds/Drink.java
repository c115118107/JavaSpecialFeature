/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.javahsds;

// 飲料類別，負責保存每項飲料的基本資料
public class Drink {
    // 儲存飲料名稱、價格及圖片路徑
    private final String name;
    private final int price;
    private final String imagePath;
     // 建構子：建立飲料物件並設定名稱、價格及圖片路徑
    public Drink(String name, int price, String imagePath) {
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
    }
    // 取得飲料名稱
    public String getName() {
        return name;
    }
    // 取得飲料價格
    public int getPrice() {
        return price;
    }
    // 取得飲料圖片路徑
    public String getImagePath() {
        return imagePath;
    }
}

