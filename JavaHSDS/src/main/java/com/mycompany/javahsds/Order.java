/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.javahsds;
import java.util.ArrayList;
// 訂單管理類別，負責新增、刪除及計算購物車金額
public class Order {
    // 儲存所有訂單項目
    private final ArrayList<OrderItem> items = new ArrayList<>();
    // 新增飲料訂單，記錄飲料、數量、甜度、冰塊及配料
    public void addItem(
        Drink drink,
        int quantity,
        String sugar,
        String ice,
        ArrayList<String> toppings
    ) {
        items.add(new OrderItem(
            drink,
            quantity,
            sugar,
            ice,
            toppings
        ));
    }
     // 取得目前購物車中的所有商品
    public ArrayList<OrderItem> getItems() {
        return items;
    }
    // 計算購物車內所有商品的總金額
    public int getTotal() {

        int total = 0;

        for (OrderItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }
    // 根據商品索引刪除指定訂單
    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }
    // 清空購物車內的所有商品
    public void clear() {
        items.clear();
    }
    // 訂單項目內部類別，記錄單筆飲料訂單資料
    public static class OrderItem {

        private final Drink drink;
        private final int quantity;
        private final String sugar;
        private final String ice;
        private final ArrayList<String> toppings;
         // 建立訂單項目並儲存顧客選擇的內容
        public OrderItem(
            Drink drink,
            int quantity,
            String sugar,
            String ice,
            ArrayList<String> toppings
        ) {
            this.drink = drink;
            this.quantity = quantity;
            this.sugar = sugar;
            this.ice = ice;
            this.toppings = new ArrayList<>(toppings);
        }
        // 計算所有配料的加價金額
        private int getToppingPrice() {

            int price = 0;

            for (String topping : toppings) {

                switch (topping) {
                    case "珍珠":
                    case "椰果":
                    case "仙草":
                        price += 10;
                        break;

                    case "布丁":
                    case "蘆薈":
                    case "芋圓":
                        price += 15;
                        break;

                    case "奶蓋":
                        price += 20;
                        break;
                }
            }

            return price;
        }
         // 計算單筆訂單的小計，包含飲料及配料價格
        public int getSubtotal() {
            return (drink.getPrice() + getToppingPrice()) * quantity;
        }
        // 組合訂單資訊，顯示飲料、數量、甜度、冰塊及配料
        public String getDescription() {

            String toppingText = toppings.isEmpty()
                ? "無配料"
                : String.join("、", toppings);

            return drink.getName()
                + " x" + quantity
                + " / " + sugar
                + " / " + ice
                + " / 配料：" + toppingText
                + " / $" + getSubtotal();
        }
    }
}
