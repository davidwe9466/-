# JavaFX 溫度換算

一個以 JavaFX 製作的攝氏轉華氏小工具，使用 GridPane 排版，並以 CSS 美化介面。

## 畫面預覽

![溫度換算畫面](screenshot.png)

要重新產生範例畫面，可執行：

```bash
mvn javafx:run "-Djavafx.args=--capture-screenshot"
```

此選項會以 25°C 顯示換算範例，並將 JavaFX 畫面存為 `screenshot.png`。

## 執行方式

需要 JDK 17 以上及 Maven。於本資料夾執行：

```bash
mvn clean javafx:run
```

也可以在 NetBeans 使用 **File → Open Project** 開啟本資料夾，再執行 Maven 的 `javafx:run` 目標。

## 專案內容

- `src/main/java/com/example/temperature/AppTemperature.java`：GridPane 介面、按鈕事件與輸入錯誤提示。
- `src/main/java/com/example/temperature/Temperature.java`：攝氏轉華氏，以及依攝氏溫度產生簡短提醒。
- `src/main/resources/com/example/temperature/style.css`：畫面樣式。
- `pom.xml`：Maven 專案設定與 JavaFX 相依套件。

## 換算方式

華氏溫度 = 攝氏溫度 × 9 ÷ 5 + 32

提醒分級：15°C 以下偏冷、15°C 以上且未滿 28°C 舒適、28°C 以上偏熱。
