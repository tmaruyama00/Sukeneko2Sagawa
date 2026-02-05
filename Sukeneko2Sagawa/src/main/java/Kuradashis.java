import java.util.ArrayList;
import java.util.List;

public class Kuradashis {

	protected static List<Sagawa> toSagawas(List<Kuradashi> kuradashis) {
		/*
		 * Set target array for sagawa
		 */
		List<Sagawa> sagawas = new ArrayList<Sagawa>();
		for (Kuradashi kuradashi : kuradashis) {
			String orderNo = kuradashi.出荷ID.trim();
			String[] addrArray = Utility.getAddress(kuradashi.配送先_都道府県名称, kuradashi.配送先_住所1);


			List<Product> products = Product.getProduct("クラダシ", kuradashi.商品名);

			for (Product product : products) {

				Sagawa sagawa = new Sagawa();
				sagawa.データ区分 =		"O";
				sagawa.受注ルート =		"クラダシ";
				sagawa.受注番号 =		orderNo;
				sagawa.注文日 =			Utility.getDatestamp();
				sagawa.注文時間 =		Utility.getTimestamp2();
				sagawa.注文者名姓 = 	kuradashi.お名前姓;
				sagawa.注文者名名 = 	kuradashi.お名前名;
				sagawa.注文者名セイ =	"";
				sagawa.注文者名メイ =	"";
				sagawa.注文者メールアドレス = "";
				sagawa.注文者郵便番号 = "";
				sagawa.注文者住所都道府県 = "";
				sagawa.注文者住所市区町村 = "";
				sagawa.注文者住所市区町村以降 = "";
				sagawa.注文者住所建物名等 = 	"";
				sagawa.注文者会社名 =	"";
				sagawa.注文者部署名 = "";
				sagawa.注文者電話番号 = "";
				sagawa.決済方法 = "";
				sagawa.決済手数料 = "0";
				sagawa.ご利用ポイント = "0";
				sagawa.獲得ポイント = "0";
				sagawa.備考注文 = "";
				sagawa.一言メモ注文 = "";
				sagawa.合計請求金額 = "";
				sagawa.会員番号自社サイト = "";
				sagawa.入金日 = "";
				sagawa.登録担当者 = "";
				sagawa.お届け先区分 = "1";
				sagawa.お届け先名姓 = kuradashi.配送先_お名前姓;
				sagawa.お届け先名名 = kuradashi.配送先_お名前名;
				sagawa.お届け先名セイ = "";
				sagawa.お届け先名メイ = "";
				sagawa.お届け先郵便番号 = kuradashi.配送先_郵便番号;
				sagawa.お届け先住所都道府県 = kuradashi.配送先_都道府県名称;
				sagawa.お届け先住所市区町村 = addrArray[0];
				sagawa.お届け先住所市区町村以降 = addrArray[1];
				sagawa.お届け先住所建物名等 = kuradashi.配送先_住所2;
				sagawa.お届け先会社名 = "";
				sagawa.お届け先部署名 = "";
				sagawa.お届け先電話番号 = kuradashi.配送先_TEL;
				if ((kuradashi.配送先_お名前姓+kuradashi.配送先_お名前名).equals(kuradashi.お名前姓+kuradashi.お名前名)) {
					sagawa.送り主区分 = "1";
					sagawa.送り主名姓 = "";
					sagawa.送り主名名 = "";
					sagawa.送り主名セイ = "";
					sagawa.送り主名メイ = "";
					sagawa.送り主郵便番号 = "141-0021";
					sagawa.送り主住所都道府県 = "東京都";
					sagawa.送り主住所市区町村 = "品川区";
					sagawa.送り主住所市区町村以降 = "上大崎3丁目2-1";
					sagawa.送り主住所建物名等 = "東京都目黒センタービル5F";
					sagawa.送り主会社名 = "クラダシ";
					sagawa.送り主部署名 = "";
					sagawa.送り主電話番号 = "03-6456-2296";
				} else {
					sagawa.送り主区分 = "9";
					sagawa.送り主名姓 = kuradashi.お名前姓;
					sagawa.送り主名名 = kuradashi.お名前名;
					sagawa.送り主名セイ = "";
					sagawa.送り主名メイ = "";
					sagawa.送り主郵便番号 = "";
					sagawa.送り主住所都道府県 = "";
					sagawa.送り主住所市区町村 = "";
					sagawa.送り主住所市区町村以降 = "";
					sagawa.送り主住所建物名等 = "";
					sagawa.送り主会社名 = "";
					sagawa.送り主部署名 = "";
					sagawa.送り主電話番号 = "";
				}
				sagawa.備考お届け先 = "";
				sagawa.一言メモお届け先 = "";
				sagawa.ギフトメッセージ = "";
				sagawa.伝票区分 = "1";
				sagawa.送り状種別 = "元払い";
				sagawa.伝票番号 = kuradashi.お問い合わせ番号;
				sagawa.代引請求金額 = "";
				sagawa.温度区分 = "通常";
				sagawa.お届け指定日 = "";
				sagawa.お届け時間帯 = "";
				sagawa.出荷予定日 = Utility.getTomorrow();
				sagawa.運送会社システム = "佐川急便";
				sagawa.一言メモ伝票 = "";
				sagawa.最終ステータス = "処理済み";
				sagawa.保留ステータス = "未保留";
				sagawa.同梱元 = "";
				sagawa.同梱先 = "";
				sagawa.商品区分 = "1";
				sagawa.商品種別 = "商品";
				sagawa.商品コード店舗 = product.code;
				sagawa.商品名 = product.name;
				sagawa.個数 = product.pcs;
				sagawa.単価 = product.price;
				sagawa.オプション１助ネコ = "";
				sagawa.オプション２助ネコ = "";
				sagawa.商品コード助ネコ = product.code;
				sagawa.未入金額 = "0";
				sagawa.送り状記事欄 = "";
				sagawa.伝票管理番号 = kuradashi.お問い合わせ番号;
				sagawa.処理ルート = "クラダシ";
				sagawa.処理済日 = "";
				sagawa.自社商品コード = product.code;
				sagawa.購入回数 = "";
				sagawa.併用支払い金額 = "0";
				sagawa.併用支払い方法名 = "";
				sagawa.消費税率 = "8";
				sagawa.消費税区分 = "税込";
				sagawa.利用ポイント内訳税率8 = "0";
				sagawa.利用ポイント内訳税率10 = "0";
				sagawa.利用ポイント内訳税率0 = "0";
				sagawa.請求金額内訳税率8 = "0";
				sagawa.請求金額内訳税率10 = "0";
				sagawa.請求金額内訳税率0 = "0";
				sagawa.消費税額内訳税率8 = "0";
				sagawa.消費税額内訳税率10 = "0";

				sagawa.小計 = product.total;
				sagawa.送料 = "0";
				sagawa.割引 = "0";
				sagawa.ラッピング = "";
				sagawa.のし = "";

				sagawas.add(sagawa);
			}
		}
		return sagawas;
	}
}