package jp.gihyo.projava.smartfridgemanager;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;

@Entity //このクラスはデータベースの表となる
public class FoodItem {
    @Id//項目ごとにデータを特定する主キー
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //主キーの番号は自動で１から順番に降る
    //IDを自動で、ダブりなく、順番に振るための標準的な設定
    private Long id;

    private String name;
    private Integer quantity;
    private Integer price;
    private LocalDate expiryDate;
}
    /*intは空の場合0がはいり、IntegerやLongはnullが入る
    今回の場合まだ在庫等のデータがないとき空（未入力）であるという状態に
    するため、上記を使用。
    小文字の int はただの数字、大文字の Integer は『空っぽ』も許容できる多機能な数字
     */