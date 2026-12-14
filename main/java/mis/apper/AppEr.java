
package mis.apper;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 *
 * @author user
 */
public class AppEr extends Application {
     private TextField amoutField; // 金額輸入框
    private TextField rateField; // 匯率輸入框
    private Text resultText;       // 顯示計算結果的文字
    private ER er = new ER();
    
    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();
        // 設定網格的對齊方式為中心
        grid.setAlignment(Pos.CENTER);
        // 設定網格線之間的間距 (水平10px, 垂直10px)
        grid.setHgap(10);
        grid.setVgap(10);
        // 設定內邊距 (上25, 右25, 下25, 左25)
        grid.setPadding(new Insets(25, 25, 25, 25));
        // 設定一個 ID，以便在 CSS 中指定樣式
        grid.setId("mainGrid");

        // --- 2. 建立 UI 元件並加入到 GridPane ---
        
        // 標題
        Text title = new Text("Exchange Rate 匯率換算器");
        title.setId("titleText");
        // (欄0, 列0, 佔用2欄, 佔用1列)
        grid.add(title, 0, 0, 2, 1);

        // 金額標籤 (Label) 和 輸入框 (TextField)
        Label amoutLabel = new Label("金額:");
        amoutLabel.getStyleClass().add("label-default");
        grid.add(amoutLabel, 0, 1);

        amoutField = new TextField();
        amoutField.setText("100");
        amoutField.getStyleClass().add("text-field-default");
        grid.add(amoutField, 1, 1);

        // 匯率標籤 (Label) 和 輸入框 (TextField)
        Label rateLabel = new Label("匯率:");
       rateLabel.getStyleClass().add("label-default");
        grid.add(rateLabel, 0, 2);

        rateField = new TextField();
        rateField.setText("32.5");
        rateField.getStyleClass().add("text-field-default");
        grid.add(rateField, 1, 2);

        // 計算按鈕 (Button)
        Button calcButton = new Button("計算");
        calcButton.setId("calcButton");
        // 設定按鈕點擊事件
        calcButton.setOnAction(e -> calculate());
        // (欄1, 列3)
        grid.add(calcButton, 1, 3);

        // 結果文字 (Text)
        resultText = new Text("轉換後金額");
        resultText.setId("resultText");
        // (欄0, 列4, 佔用2欄, 佔用1列)
        grid.add(resultText, 0, 4, 2, 1);

       

        
        // --- 3. 設定 Scene 和 Stage ---
        Scene scene = new Scene(grid, 500, 440);
        // 載入 CSS 檔案
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        primaryStage.setTitle("JavaFX 匯率換算器");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

   public  void calculate(){
        resultText.getStyleClass().removeAll("result-normal", "result-error");
        try {
            // 1. 讀取輸入 (ER 類別的金額、匯率是正數)
            double amout = Double.parseDouble(amoutField.getText()); // 金額
            double rate = Double.parseDouble(rateField.getText()); // 匯率

            // 檢查輸入是否合法 (金額和匯率必須大於 0)
            if (amout <= 0 || rate <= 0) {
                resultText.setText("請輸入大於 0 的數字！");
                resultText.getStyleClass().add("result-error");
                return;
            }

            // 2. 把金額、匯率交給 ER 物件
            er.setAmout(amout);
            er.setRate(rate);


            String result = String.format("轉換後金額: %.1f元\n", er.toTWD());
            resultText.setText(result);
            resultText.getStyleClass().add("result-normal");

        } catch (NumberFormatException e) {
            // 輸入的不是正數 (例如空白、文字或 -1)
            resultText.setText("請輸入整數！");
            resultText.getStyleClass().add("result-error");
        }
   }
   
    public static void main(String[] args) {
        launch(args);
    }
    
}

