
import com.orangesignal.csv.annotation.CsvColumn;
import com.orangesignal.csv.annotation.CsvEntity;

@CsvEntity(header = false)

public class SagawaB extends Malls {

	/*
		出荷状況 伝票種別 受注番号 № 出荷予定日 出荷日 商品コード 商品名称 サイズ カラー 出荷予定数 出荷数
		納品書番号（ＣＤ有り） 納品書番号（ＣＤ無し） 問合わせ番号 出荷指示番号 出荷先コード 出荷先名 倉庫ｺｰﾄﾞ
		事業部/ブランド 上代 金額 発注番号 個口数 運送会社 便種"
	 */

	@CsvColumn(position = 0)
    public String 出荷状況;

    @CsvColumn(position = 1)
    public String 伝票種別;

    @CsvColumn(position = 2)
    public String 受注番号;

    @CsvColumn(position = 3)
    public String No;

    @CsvColumn(position = 4)
    public String 出荷予定日;

    @CsvColumn(position = 5)
    public String 出荷日;

    @CsvColumn(position = 6)
    public String 商品コード;

    @CsvColumn(position = 7)
    public String 商品名称;

    @CsvColumn(position = 8)
    public String サイズ;

    @CsvColumn(position = 9)
    public String カラー;

    @CsvColumn(position = 10)
    public String 出荷予定数;

    @CsvColumn(position = 11)
    public String 出荷数;

    @CsvColumn(position = 12)
    public String 納品書番号ＣＤ有り;

    @CsvColumn(position = 13)
    public String 納品書番号ＣＤ無し;

    @CsvColumn(position = 14)
    public String 問合わせ番号;

    @CsvColumn(position = 15)
    public String 出荷指示番号;

    @CsvColumn(position = 16)
    public String 出荷先コード;

    @CsvColumn(position = 17)
    public String 出荷先名;

    @CsvColumn(position = 18)
    public String 倉庫コード;

    @CsvColumn(position = 19)
    public String 事業部ブランド;

    @CsvColumn(position = 20)
    public String 上代;

    @CsvColumn(position = 21)
    public String 金額;

    @CsvColumn(position = 22)
    public String 発注番号;

    @CsvColumn(position = 23)
    public String 個口数;

    @CsvColumn(position = 24)
    public String 運送会社;

    @CsvColumn(position = 25)
    public String 便種;
}