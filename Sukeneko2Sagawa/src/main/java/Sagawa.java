
import com.orangesignal.csv.annotation.CsvColumn;
import com.orangesignal.csv.annotation.CsvEntity;

@CsvEntity(header = false)

public class Sagawa {

	/*
	データ区分	受注ルート	受注番号	注文日	注文時間	注文者名（姓）	注文者名（名）	注文者名（セイ）	注文者名（メイ）
	注文者メールアドレス	注文者郵便番号	注文者住所（都道府県）	注文者住所（市区町村）	注文者住所（市区町村以降）
	注文者住所（建物名等）	注文者会社名	注文者部署名	注文者電話番号	決済方法	決済手数料	ご利用ポイント
	獲得ポイント	備考（注文）	一言メモ（注文）	合計請求金額	会員番号（自社サイト）	入金日	登録担当者
	お届け先区分	お届け先名（姓）	お届け先名（名）	お届け先名（セイ）	お届け先名（メイ）	お届け先郵便番号
	お届け先住所（都道府県）	お届け先住所（市区町村）	お届け先住所（市区町村以降）	お届け先住所（建物名等）
	お届け先会社名	お届け先部署名	お届け先電話番号	送り主区分	送り主名（姓）	送り主名（名）	送り主名（セイ）
	送り主名（メイ）	送り主郵便番号	送り主住所（都道府県）	送り主住所（市区町村）	送り主住所（市区町村以降）
	送り主住所（建物名等）	送り主会社名	送り主部署名	送り主電話番号	備考（お届け先）	一言メモ（お届け先）	ギフトメッセージ
	伝票区分	送り状種別	伝票番号	代引請求金額	温度区分	お届け指定日	お届け時間帯	出荷予定日	運送会社システム
	一言メモ（伝票）	最終ステータス	保留ステータス	同梱元	同梱先	商品区分	商品種別	商品コード（店舗）	商品名
	個数	単価	オプション１（助ネコ）	オプション２（助ネコ）	商品コード（助ネコ）	未入金額	送り状記事欄	伝票管理番号
	処理ルート	処理済日	自社商品コード	購入回数	併用支払い金額	併用支払い方法名	消費税率	消費税区分
	利用ポイント内訳（税率8%）	利用ポイント内訳（税率10%）	利用ポイント内訳（税率0%）	請求金額内訳（税率8%）
	請求金額内訳（税率10%）	請求金額内訳（税率0%）	消費税額内訳（税率8%）	消費税額内訳（税率10%）
	小計
	*/
	@CsvColumn(position = 0)
    public String データ区分;

	@CsvColumn(position = 1)
    public String 受注ルート;

    @CsvColumn(position = 2)
    public String 受注番号;

    @CsvColumn(position = 3)
    public String 注文日;

    @CsvColumn(position = 4)
    public String 注文時間;

    @CsvColumn(position = 5)
    public String 注文者名姓;

    @CsvColumn(position = 6)
    public String 注文者名名;

    @CsvColumn(position = 7)
    public String 注文者名セイ;

    @CsvColumn(position = 8)
    public String 注文者名メイ;

    @CsvColumn(position = 9)
    public String 注文者メールアドレス;

    @CsvColumn(position = 10)
    public String 注文者郵便番号;

    @CsvColumn(position = 11)
    public String 注文者住所都道府県;

    @CsvColumn(position = 12)
    public String 注文者住所市区町村;

    @CsvColumn(position = 13)
    public String 注文者住所市区町村以降;

    @CsvColumn(position = 14)
    public String 注文者住所建物名等;

    @CsvColumn(position = 15)
    public String 注文者会社名;

    @CsvColumn(position = 16)
    public String 注文者部署名;

    @CsvColumn(position = 17)
    public String 注文者電話番号;

    @CsvColumn(position = 18)
    public String 決済方法;

    @CsvColumn(position = 19)
    public String 決済手数料;

    @CsvColumn(position = 20)
    public String ご利用ポイント;

    @CsvColumn(position = 21)
    public String 獲得ポイント;

    @CsvColumn(position = 22)
    public String 備考注文;

    @CsvColumn(position = 23)
    public String 一言メモ注文;

    @CsvColumn(position = 24)
    public String 合計請求金額;

    @CsvColumn(position = 25)
    public String 会員番号自社サイト;

    @CsvColumn(position = 26)
    public String 入金日;

    @CsvColumn(position = 27)
    public String 登録担当者;

    @CsvColumn(position = 28)
    public String お届け先区分;

    @CsvColumn(position = 29)
    public String お届け先名姓;

    @CsvColumn(position = 30)
    public String お届け先名名;

    @CsvColumn(position = 31)
    public String お届け先名セイ;

    @CsvColumn(position = 32)
    public String お届け先名メイ;

    @CsvColumn(position = 33)
    public String お届け先郵便番号;

    @CsvColumn(position = 34)
    public String お届け先住所都道府県;

    @CsvColumn(position = 35)
    public String お届け先住所市区町村;

    @CsvColumn(position = 36)
    public String お届け先住所市区町村以降;

    @CsvColumn(position = 37)
    public String お届け先住所建物名等;

    @CsvColumn(position = 38)
    public String お届け先会社名;

    @CsvColumn(position = 39)
    public String お届け先部署名;

    @CsvColumn(position = 40)
    public String お届け先電話番号;

    @CsvColumn(position = 41)
    public String 送り主区分;

    @CsvColumn(position = 42)
    public String 送り主名姓;

    @CsvColumn(position = 43)
    public String 送り主名名;

    @CsvColumn(position = 44)
    public String 送り主名セイ;

    @CsvColumn(position = 45)
    public String 送り主名メイ;

    @CsvColumn(position = 46)
    public String 送り主郵便番号;

    @CsvColumn(position = 47)
    public String 送り主住所都道府県;

    @CsvColumn(position = 48)
    public String 送り主住所市区町村;

    @CsvColumn(position = 49)
    public String 送り主住所市区町村以降;

    @CsvColumn(position = 50)
    public String 送り主住所建物名等;

    @CsvColumn(position = 51)
    public String 送り主会社名;

    @CsvColumn(position = 52)
    public String 送り主部署名;

    @CsvColumn(position = 53)
    public String 送り主電話番号;

    @CsvColumn(position = 54)
    public String 備考お届け先;

    @CsvColumn(position = 55)
    public String 一言メモお届け先;

    @CsvColumn(position = 56)
    public String ギフトメッセージ;

    @CsvColumn(position = 57)
    public String 伝票区分;

    @CsvColumn(position = 58)
    public String 送り状種別;

    @CsvColumn(position = 59)
    public String 伝票番号;

    @CsvColumn(position = 60)
    public String 代引請求金額;

    @CsvColumn(position = 61)
    public String 温度区分;

    @CsvColumn(position = 62)
    public String お届け指定日;

    @CsvColumn(position = 63)
    public String お届け時間帯;

    @CsvColumn(position = 64)
    public String 出荷予定日;

    @CsvColumn(position = 65)
    public String 運送会社システム;

    @CsvColumn(position = 66)
    public String 一言メモ伝票;

    @CsvColumn(position = 67)
    public String 最終ステータス;

    @CsvColumn(position = 68)
    public String 保留ステータス;

    @CsvColumn(position = 69)
    public String 同梱元;

    @CsvColumn(position = 70)
    public String 同梱先;

    @CsvColumn(position = 71)
    public String 商品区分;

    @CsvColumn(position = 72)
    public String 商品種別;

    @CsvColumn(position = 73)
    public String 商品コード店舗;

    @CsvColumn(position = 74)
    public String 商品名;

    @CsvColumn(position = 75)
    public String 個数;

    @CsvColumn(position = 76)
    public String 単価;

    @CsvColumn(position = 77)
    public String オプション１助ネコ;

    @CsvColumn(position = 78)
    public String オプション２助ネコ;

    @CsvColumn(position = 79)
    public String 商品コード助ネコ;

    @CsvColumn(position = 80)
    public String 未入金額;

    @CsvColumn(position = 81)
    public String 送り状記事欄;

    @CsvColumn(position = 82)
    public String 伝票管理番号;

    @CsvColumn(position = 83)
    public String 処理ルート;

    @CsvColumn(position = 84)
    public String 処理済日;

    @CsvColumn(position = 85)
    public String 自社商品コード;

    @CsvColumn(position = 86)
    public String 購入回数;

    @CsvColumn(position = 87)
    public String 併用支払い金額;

    @CsvColumn(position = 88)
    public String 併用支払い方法名	;

    @CsvColumn(position = 89)
    public String 消費税率;

    @CsvColumn(position = 90)
    public String 消費税区分;

    @CsvColumn(position = 91)
    public String 利用ポイント内訳税率8;

    @CsvColumn(position = 92)
    public String 利用ポイント内訳税率10;

    @CsvColumn(position = 93)
    public String 利用ポイント内訳税率0;

    @CsvColumn(position = 94)
    public String 請求金額内訳税率8;

    @CsvColumn(position = 95)
    public String 請求金額内訳税率10;

    @CsvColumn(position = 96)
    public String 請求金額内訳税率0;

    @CsvColumn(position = 97)
    public String 消費税額内訳税率8;

    @CsvColumn(position = 98)
    public String 消費税額内訳税率10;

    @CsvColumn(position = 99)
    public String 小計;

    @CsvColumn(position = 100)
    public String 送料;

    @CsvColumn(position = 101)
    public String 割引;

    @CsvColumn(position = 102)
    public String ラッピング;

    @CsvColumn(position = 103)
    public String のし;

}