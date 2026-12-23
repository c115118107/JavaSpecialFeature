/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package com.mycompany.javahsds;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;
// 飲料點餐系統主程式
// 負責建立點餐介面、處理使用者操作及管理購物車

public class AppDrinkOrder extends Application {

    // 建立訂單物件，負責管理購物車資料
    private final Order order = new Order();
    // 購物車顯示區域及總金額標籤
    private final VBox cartBox = new VBox(10);
    private final Label totalLabel = new Label("總金額：$0");
    // 設定飲料購買數量
    private final TextField quantityField = new TextField("1");
    // 甜度與冰塊選擇
    private final ComboBox<String> sugarBox = new ComboBox<>();
    private final ComboBox<String> iceBox = new ComboBox<>();
    // 配料選擇，可同時勾選多種配料
    private final CheckBox pearlBox = new CheckBox("珍珠 (+10元)");
    private final CheckBox coconutBox = new CheckBox("椰果 (+10元)");
    private final CheckBox puddingBox = new CheckBox("布丁 (+15元)");
    private final CheckBox grassJellyBox = new CheckBox("仙草 (+10元)");
    private final CheckBox aloeBox = new CheckBox("蘆薈 (+15元)");
    private final CheckBox taroBallBox = new CheckBox("芋圓 (+15元)");
    private final CheckBox cheeseBox = new CheckBox("奶蓋 (+20元)");

    private Drink selectedDrink;

    private Stage mainStage;
    private Scene mainScene;

    private final Drink[] drinks = {
        new Drink("珍珠奶茶", 55, "/images/pearl.png"),
        new Drink("檸檬綠茶", 45, "/images/lemon.png"),
        new Drink("黑糖鮮奶", 60, "/images/brown.png"),
        new Drink("百香綠茶", 50, "/images/passion.png"),
        new Drink("四季春茶", 35, "/images/tea.png"),
        new Drink("芒果青茶", 55, "/images/mango.png")
    };

    // 建立 JavaFX 主畫面，設定飲料菜單、客製化選項及購物車
    @Override
    public void start(Stage stage) {

        mainStage = stage;

        Label title = new Label("茶時光 TEA TIME");
        title.getStyleClass().add("title");

        HBox header = new HBox(title);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));

        GridPane menuGrid = new GridPane();
        menuGrid.setHgap(15);
        menuGrid.setVgap(15);
        menuGrid.setPadding(new Insets(20));
        // 將所有飲料商品建立成卡片並排列在菜單中
        for (int i = 0; i < drinks.length; i++) {
            menuGrid.add(
                    createDrinkCard(drinks[i]),
                    i % 3,
                    i / 3
            );
        }

        Label menuTitle = new Label("飲料菜單");
        menuTitle.getStyleClass().add("subtitle");

        VBox menuArea = new VBox(menuTitle, menuGrid);
        menuArea.setPadding(new Insets(15));

        Label settingTitle = new Label("飲料客製化");
        settingTitle.getStyleClass().add("subtitle");
        // 設定飲料甜度及冰塊的選擇項目
        sugarBox.getItems().addAll(
                "正常糖", "半糖", "微糖", "無糖"
        );
        sugarBox.setValue("正常糖");

        iceBox.getItems().addAll(
                "正常冰", "少冰", "微冰", "去冰"
        );
        iceBox.setValue("正常冰");

        quantityField.setPromptText("輸入購買數量");
        quantityField.setOnAction(e -> addSelectedDrink());
        // 建立配料選擇區，讓顧客可以複選不同配料
        VBox toppingBox = new VBox(
                8,
                new Label("選擇配料（可複選）"),
                pearlBox,
                coconutBox,
                puddingBox,
                grassJellyBox,
                aloeBox,
                taroBallBox,
                cheeseBox
        );

        VBox settingBox = new VBox(
                10,
                new Label("甜度"),
                sugarBox,
                new Label("冰塊"),
                iceBox,
                toppingBox,
                new Label("購買數量"),
                quantityField
        );

        settingBox.setPadding(new Insets(15));
        settingBox.getStyleClass().add("card");
        // 建立購物車顯示區域，並設定清空及結帳按鈕
        Label cartTitle = new Label("購物車");
        cartTitle.getStyleClass().add("subtitle");

        ScrollPane scrollPane = new ScrollPane(cartBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(300);
        scrollPane.setMinHeight(250);
        scrollPane.setMaxHeight(350);

        Button clearButton = new Button("清空購物車");
        clearButton.setOnAction(e -> {
            order.clear();
            updateCart();
        });

        Button checkoutButton = new Button("前往結帳");
        checkoutButton.getStyleClass().add("checkout-button");
        checkoutButton.setOnAction(e -> showCheckoutPage());

        totalLabel.getStyleClass().add("total");

        VBox rightArea = new VBox(
                15,
                settingTitle,
                settingBox,
                cartTitle,
                scrollPane,
                totalLabel,
                clearButton,
                checkoutButton
        );

        rightArea.setPadding(new Insets(20));
        rightArea.setPrefWidth(330);
        rightArea.setMinWidth(330);

        ScrollPane rightScrollPane = new ScrollPane(rightArea);
        rightScrollPane.setFitToWidth(true);
        rightScrollPane.setFitToHeight(false);
        rightScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        rightScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        rightScrollPane.setPrefWidth(350);
        rightScrollPane.setMaxHeight(Double.MAX_VALUE);

        HBox mainArea = new HBox(menuArea, rightScrollPane);

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(mainArea);

        mainScene = new Scene(root, 1200, 800);
        // 載入 CSS 樣式表，美化 JavaFX 操作介面
        var css = getClass().getResource("/css/style.css");

        if (css != null) {
            mainScene.getStylesheets().add(css.toExternalForm());
        }

        stage.setTitle("茶時光手搖飲料店");
        stage.setScene(mainScene);
        stage.show();
    }

    // 建立單一飲料商品卡片，顯示圖片、名稱、價格及下單按鈕
    private VBox createDrinkCard(Drink drink) {

        ImageView imageView = new ImageView();

        var imageUrl = getClass().getResource(drink.getImagePath());

        if (imageUrl != null) {
            Image image = new Image(imageUrl.toExternalForm());
            imageView.setImage(image);
        }

        imageView.setFitWidth(130);
        imageView.setFitHeight(110);
        imageView.setPreserveRatio(true);

        Label name = new Label(drink.getName());
        Label price = new Label("$" + drink.getPrice());

        Button button = new Button("立即下單");

        button.setOnAction(e -> {
            selectedDrink = drink;
            addSelectedDrink();
        });

        VBox card = new VBox(
                10, imageView, name, price, button
        );

        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(15));
        card.setPrefWidth(180);
        card.getStyleClass().add("card");

        return card;
    }

    // 處理飲料下單，檢查購買數量並記錄甜度、冰塊及配料
    // 完成下單後更新購物車並重設配料選項
    private void addSelectedDrink() {

        if (selectedDrink == null) {
            showAlert("請先選擇一項飲料！");
            return;
        }
        //使用try-catch檢查使用者輸入的購買數量
        try {
            int quantity = Integer.parseInt(quantityField.getText());

            if (quantity <= 0) {
                throw new NumberFormatException();
            }

            ArrayList<String> toppings = new ArrayList<>();

            if (pearlBox.isSelected()) {
                toppings.add("珍珠");
            }
            if (coconutBox.isSelected()) {
                toppings.add("椰果");
            }
            if (puddingBox.isSelected()) {
                toppings.add("布丁");
            }
            if (grassJellyBox.isSelected()) {
                toppings.add("仙草");
            }
            if (aloeBox.isSelected()) {
                toppings.add("蘆薈");
            }
            if (taroBallBox.isSelected()) {
                toppings.add("芋圓");
            }
            if (cheeseBox.isSelected()) {
                toppings.add("奶蓋");
            }

            order.addItem(
                    selectedDrink,
                    quantity,
                    sugarBox.getValue(),
                    iceBox.getValue(),
                    toppings
            );

            updateCart();

            quantityField.setText("1");

            pearlBox.setSelected(false);
            coconutBox.setSelected(false);
            puddingBox.setSelected(false);
            grassJellyBox.setSelected(false);
            aloeBox.setSelected(false);
            taroBallBox.setSelected(false);
            cheeseBox.setSelected(false);

        } catch (NumberFormatException e) {
            showAlert("請輸入大於 0 的整數數量！");
        }
    }

    // 更新購物車內容，顯示訂單明細及刪除按鈕
    // 同時重新計算並顯示購物車總金額
    private void updateCart() {

        cartBox.getChildren().clear();

        for (int i = 0; i < order.getItems().size(); i++) {

            final int index = i;

            Order.OrderItem item = order.getItems().get(i);

            Label label = new Label(item.getDescription());
            label.setWrapText(true);
            label.setMaxWidth(Double.MAX_VALUE);

            Button deleteButton = new Button("刪除");
            deleteButton.setMinWidth(55);
            deleteButton.setPrefWidth(55);
            deleteButton.setMaxWidth(55);

            deleteButton.setOnAction(e -> {
                order.removeItem(index);
                updateCart();
            });

            HBox row = new HBox(8, label, deleteButton);
            row.setAlignment(Pos.CENTER_LEFT);

            HBox.setHgrow(label, Priority.ALWAYS);

            cartBox.getChildren().add(row);

        }

        totalLabel.setText("總金額：$" + order.getTotal());
    }

    // 建立結帳完成畫面，顯示訂單明細及付款金額
    // 提供返回點餐功能
    private void showCheckoutPage() {

        if (order.getItems().isEmpty()) {
            showAlert("購物車是空的，請先選擇飲料！");
            return;
        }

        VBox checkoutBox = new VBox(20);
        checkoutBox.setAlignment(Pos.CENTER);
        checkoutBox.setPadding(new Insets(30));

        Label successTitle = new Label("✓ 下單完成，請至櫃台付款！");
        successTitle.getStyleClass().add("title");

        Label detailTitle = new Label("訂單明細");
        detailTitle.getStyleClass().add("subtitle");

        VBox detailBox = new VBox(10);
        detailBox.setAlignment(Pos.CENTER);

        for (Order.OrderItem item : order.getItems()) {
            Label label = new Label(item.getDescription());
            detailBox.getChildren().add(label);
        }

        Label finalTotal = new Label(
                "應付金額：$" + order.getTotal()
        );

        finalTotal.getStyleClass().add("total");

        Button backButton = new Button("返回點餐");

        backButton.setOnAction(e -> {
            order.clear();
            updateCart();
            selectedDrink = null;
            mainStage.setScene(mainScene);
        });

        checkoutBox.getChildren().addAll(
                successTitle,
                detailTitle,
                detailBox,
                finalTotal,
                backButton
        );

        BorderPane checkoutRoot = new BorderPane();
        checkoutRoot.setCenter(checkoutBox);

        Scene checkoutScene = new Scene(checkoutRoot, 1200, 800);

        var css = getClass().getResource("/css/style.css");

        if (css != null) {
            checkoutScene.getStylesheets().add(css.toExternalForm());
        } 
        mainStage.setScene(checkoutScene);
    }

    // 顯示警告視窗，提醒使用者輸入錯誤或操作問題
    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("提醒");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
