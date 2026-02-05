
import com.orangesignal.csv.annotation.CsvColumn;
import com.orangesignal.csv.annotation.CsvEntity;

@CsvEntity(header = false)

public class Kuradashi extends Malls {

	/*
	 出荷ID 商品名 配送先_お名前(姓) 配送先_お名前(名) 配送先_郵便番号 配送先_都道府県(名称) 配送先_住所1 配送先_住所2
	 配送先_TEL クラダシ電話番号 クラダシ郵便番号 クラダシ住所 クラダシ名 送り主： お名前(姓) お名前(名) 個数 会社名
	 お問い合わせ番号 出荷日
	 */

	@CsvColumn(position = 0)
    public String 出荷ID;

    @CsvColumn(position = 1)
    public String 商品名;

    @CsvColumn(position = 2)
    public String	配送先_お名前姓;

    @CsvColumn(position = 3)
    public String 配送先_お名前名;

    @CsvColumn(position = 4)
    public String 配送先_郵便番号;

    @CsvColumn(position = 5)
    public String 配送先_都道府県名称;

    @CsvColumn(position = 6)
    public String 配送先_住所1;

    @CsvColumn(position = 7)
    public String 配送先_住所2;

    @CsvColumn(position = 8)
    public String 配送先_TEL;

    @CsvColumn(position = 9)
    public String クラダシ電話番号;

    @CsvColumn(position = 10)
    public String  クラダシ郵便番号;

    @CsvColumn(position = 11)
    public String  クラダシ住所;

    @CsvColumn(position = 12)
    public String  クラダシ名;

    @CsvColumn(position = 13)
    public String  送り主;

    @CsvColumn(position = 14)
    public String お名前姓;

    @CsvColumn(position = 15)
    public String お名前名;

    @CsvColumn(position = 16)
    public String 個数;

    @CsvColumn(position = 17)
    public String 会社名;

    @CsvColumn(position = 18)
    public String お問い合わせ番号;

    @CsvColumn(position = 19)
    public String 出荷日;

}