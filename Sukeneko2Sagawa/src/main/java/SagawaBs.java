import java.util.ArrayList;
import java.util.List;

public class SagawaBs {

	protected static List<Sukeneko> toSukenekos(List<SagawaB> sagawabs) {

		String currentOrder="";
		int	iTotal = 0;
		List<String> totals = new ArrayList<String>();

		for (SagawaB sagawab : sagawabs) {
			if (!(currentOrder.equals(""))&&
					!(currentOrder.equals(sagawab.受注番号))) {
				totals.add(Integer.toString(iTotal));
				iTotal=0;
			}
			currentOrder=sagawab.受注番号;
			iTotal += Integer.parseInt(sagawab.上代)*Integer.parseInt(sagawab.出荷数);
		}
		totals.add(Integer.toString(iTotal));

		currentOrder="";
		int index=0;
		String sTotal="";
		List<Sukeneko> sukenekos = new ArrayList<Sukeneko>();

		int shouhinKubun = 0;
		for (SagawaB sagawab : sagawabs) {

			if (!(currentOrder.equals(sagawab.受注番号))) {
				currentOrder=sagawab.受注番号;
				sTotal = totals.get(index++);
			}

			Sukeneko sukeneko = new Sukeneko();

			sukeneko.データ区分 = "O";
			sukeneko.受注ルート = "卸";
			sukeneko.受注番号 = sagawab.受注番号;
			sukeneko.注文日 =	Utility.changeDateFormat(sagawab.出荷予定日);
			sukeneko.注文時間 =	"";
			sukeneko.注文者名姓 = sagawab.出荷先名;
			sukeneko.注文者名名 = "";
			sukeneko.注文者名セイ = "";
			sukeneko.注文者名メイ = "";
			sukeneko.注文者メールアドレス = "";
			sukeneko.注文者郵便番号 = "";
			sukeneko.注文者住所都道府県 = "";
			sukeneko.注文者住所市区町村 = "";
			sukeneko.注文者住所市区町村以降 = "";
			sukeneko.注文者住所建物名等 = "";
			sukeneko.注文者会社名 = sagawab.出荷先名;
			sukeneko.注文者部署名 = "";
			sukeneko.注文者電話番号 = "";
			sukeneko.決済方法 = "銀行振込（後払い）";
			sukeneko.決済手数料 = "0";
			sukeneko.ご利用ポイント = "0";
			sukeneko.獲得ポイント = "0";
			sukeneko.備考注文 = "";
			sukeneko.一言メモ注文 = "";
			sukeneko.合計請求金額 = sTotal;
			sukeneko.会員番号自社サイト = "";
			sukeneko.入金日 = "";
			sukeneko.登録担当者 = "";
			sukeneko.お届け先区分 = "1";
			sukeneko.お届け先名姓 = "";
			sukeneko.お届け先名名 = "";
			sukeneko.お届け先名セイ = "";
			sukeneko.お届け先名メイ = "";
			sukeneko.お届け先郵便番号 = "";
			sukeneko.お届け先住所都道府県 = "";
			sukeneko.お届け先住所市区町村 = "";
			sukeneko.お届け先住所市区町村以降 = "";
			sukeneko.お届け先住所建物名等 = "";
			sukeneko.お届け先会社名 = "";
			sukeneko.お届け先部署名 = "";
			sukeneko.お届け先電話番号 = "";
			sukeneko.送り主区分 = "1";
			sukeneko.送り主名姓 = "";
			sukeneko.送り主名名 = "";
			sukeneko.送り主名セイ = "";
			sukeneko.送り主名メイ = "";
			sukeneko.送り主郵便番号 = "";
			sukeneko.送り主住所都道府県 = "";
			sukeneko.送り主住所市区町村 = "";
			sukeneko.送り主住所市区町村以降 = "";
			sukeneko.送り主住所建物名等 = "";
			sukeneko.送り主会社名 = "";
			sukeneko.送り主部署名 = "";
			sukeneko.送り主電話番号 = "";
			sukeneko.備考お届け先 = "";
			sukeneko.一言メモお届け先 = "";
			sukeneko.ギフトメッセージ = "";
			sukeneko.伝票区分 = "1";
			sukeneko.送り状種別 = "発払い";
			sukeneko.伝票番号 = "";
			sukeneko.代引請求金額 = "0";
			sukeneko.温度区分 = "";
			sukeneko.お届け指定日 = "";
			sukeneko.お届け時間帯 = "指定なし";
			sukeneko.出荷予定日 = Utility.changeDateFormat(sagawab.出荷予定日);
			sukeneko.運送会社システム = "";
			sukeneko.一言メモ伝票 = "";
			sukeneko.最終ステータス = "";
			sukeneko.保留ステータス = "";
			sukeneko.同梱元 = "";
			sukeneko.同梱先 = "";
			shouhinKubun++;
			sukeneko.商品区分 = Integer.toString(shouhinKubun);
			if (sagawab.商品コード.startsWith("109"))
				sukeneko.商品種別 = "セット商品";
			else
				sukeneko.商品種別 = "商品";
			sukeneko.商品コード店舗 = sagawab.商品コード;
			sukeneko.商品名 = sagawab.商品名称;
			sukeneko.個数 = sagawab.出荷数;
			sukeneko.単価 = sagawab.上代;
			sukeneko.オプション１助ネコ = "";
			sukeneko.オプション２助ネコ = "";
			sukeneko.商品コード助ネコ = sagawab.商品コード;
			sukeneko.未入金額 = "0";
			sukeneko.送り状記事欄 = "";
			sukeneko.伝票管理番号 = sagawab.問合わせ番号;
			sukeneko.処理ルート = sagawab.出荷先名;
			sukeneko.処理済日 = Utility.changeDateFormat(sagawab.出荷日);
			sukeneko.自社商品コード = sagawab.商品コード;
			sukeneko.購入回数 = "";
			sukeneko.併用支払い金額 = "";
			sukeneko.併用支払い方法名 = "";
			sukeneko.消費税率 = "";
			sukeneko.消費税区分 = "";
			sukeneko.利用ポイント内訳税率8 = "";
			sukeneko.利用ポイント内訳税率10 = "";
			sukeneko.利用ポイント内訳税率0 = "";
			sukeneko.請求金額内訳税率8 = "";
			sukeneko.請求金額内訳税率10 = "";
			sukeneko.請求金額内訳税率0 = "";
			sukeneko.消費税額内訳税率8 = "";
			sukeneko.消費税額内訳税率10 = "";

			sukenekos.add(sukeneko);
		}

		return sukenekos;
	}
}
