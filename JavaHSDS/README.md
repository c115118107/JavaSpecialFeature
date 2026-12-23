---
title: README

---

茶時光 TEA TIME－飲料點餐系統
```
本專案是一套飲料點餐系統，提供顧客選擇飲料、調整甜度與冰塊、添加配料及管理購物車，讓點餐過程更加方便。
```
操作影片
```
windows內建螢幕錄影錄不到甜度冰塊選擇列表和警告視窗，改為用其他錄影程式，但由於沒vip只能錄製1分鐘的影片
```
https://youtu.be/-HyDPNrZ_78

執行畫面

1. 點餐主畫面：

<img width="1195" height="823" alt="主畫面" src="https://github.com/user-attachments/assets/cb5fb43e-f6e3-4bea-906b-68b57e383065" />

<img width="1200" height="821" alt="主畫面2" src="https://github.com/user-attachments/assets/2a5aa7d7-4293-4132-a0e7-6868a2ef139c" />

2. 輸入錯誤時的提醒：
<img width="1198" height="822" alt="錯誤畫面3" src="https://github.com/user-attachments/assets/54167016-bb88-4c03-a9aa-90eaa1d92e4e" />


<img width="1197" height="824" alt="錯誤畫面2" src="https://github.com/user-attachments/assets/29211599-07a1-49e1-8957-37d6022cd150" />

4. 結帳畫面：

<img width="1197" height="818" alt="結帳畫面" src="https://github.com/user-attachments/assets/54188188-1964-4d7e-9362-9e6f6f82ab18
 
![image](https://hackmd.io/_uploads/rJ0zb4tZ7l.png)
功能:
```


飲料選擇： 提供珍珠奶茶、檸檬綠茶、黑糖鮮奶、百香綠茶、四季春茶及芒果青茶六種飲品。

甜度選擇： 提供正常糖、半糖、微糖及無糖。

冰塊選擇： 提供正常冰、少冰、微冰及去冰。

配料選擇： 提供珍珠、椰果、布丁、仙草、蘆薈、芋圓及奶蓋，可同時選擇多種配料。

數量設定： 可以自行輸入飲料購買數量。

購物車管理： 可以查看訂單內容、刪除指定商品或清空購物車。

自動計算金額： 根據飲料價格、配料費用及購買數量計算總金額。

結帳功能： 顯示訂單明細及應付金額。

錯誤處理： 當輸入非正整數或購物車沒有商品時，顯示提醒訊息，避免程式因錯誤操作而中斷。
```
程式架構:
```
AppDrinkOrder.java：主程式，負責建立 JavaFX 點餐介面、處理使用者操作、更新購物車及顯示結帳畫面。

Drink.java：飲料商品類別，負責保存飲料名稱、價格及圖片路徑。

Order.java：訂單管理類別，負責新增、刪除及清空訂單，並計算總金額。

OrderItem：訂單項目類別，負責保存飲料數量、甜度、冰塊及配料資訊，並計算單項金額。

style.css：負責設定程式介面的顏色、字體、按鈕及版面樣式。

images/：存放六種飲料商品圖片。
```

作者:林王耀

系級：資管系
