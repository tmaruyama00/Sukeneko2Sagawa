import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Sukenekos {

	protected static List<Sagawa> toSagawas(List<Sukeneko> sukenekos) {
		/*
		 * Prepare additional column order wise
		 */
		List<AdditionalColumn> additionalColumns = new ArrayList<AdditionalColumn>();
		additionalColumns = preProcess(sukenekos);

		/*
		 * Set target array for sagawa
		 */
		List<Sagawa> sagawas = new ArrayList<Sagawa>();
		sagawas = mainProcess(sukenekos, additionalColumns);

		return sagawas;
	}

	private static class AdditionalColumn {
		String total;
		String commission;
		String postage;
		String discount;
		String wrapping;
		String nosi;
	}

	static Pattern pWrapping = Pattern.compile("ラッピング");
	static Pattern pNoshi = Pattern.compile("熨斗|のし");
	static Pattern pCoupon = Pattern.compile("クーポン|値引き");

	static Pattern furoshikiSet = Pattern.compile("109002226|109002227|109002228|109002229");

	private static List<AdditionalColumn> preProcess(List<Sukeneko> sukenekos) {
		Integer iTotal=0, iPostage=0, iDiscount=0, iCommission=0;
		String wrapping="", nosi="", currentOrder="";

		List<AdditionalColumn> additionalColumns = new ArrayList<AdditionalColumn>();

		for (Sukeneko sukeneko : sukenekos) {
			if (currentOrder.equals(""))
				iCommission=Integer.parseInt(sukeneko.決済手数料);
			else if (!(currentOrder.equals(sukeneko.受注番号))) {

				AdditionalColumn additionalColumn = new AdditionalColumn();

				additionalColumn.total = iTotal.toString();
				additionalColumn.commission = iCommission.toString();
				additionalColumn.postage = iPostage.toString();
				additionalColumn.discount = iDiscount.toString();
				additionalColumn.wrapping = wrapping;
				additionalColumn.nosi = nosi;
				additionalColumns.add(additionalColumn);

				iTotal=0;
				iCommission=Integer.parseInt(sukeneko.決済手数料);
				iPostage=0;
				iDiscount=0;
				wrapping="";
				nosi="";
			}
			currentOrder=sukeneko.受注番号;

			switch(sukeneko.商品種別) {
			case "商品":
			case "セット商品":
				iTotal += Integer.parseInt(sukeneko.個数)*Integer.parseInt(sukeneko.単価);
				break;
			case "代引き手数料":
				iCommission += Integer.parseInt(sukeneko.単価);
				break;
			case "送料":
				iPostage=Integer.parseInt(sukeneko.単価);
				break;
			case "ギフト":
				if (pWrapping.matcher(sukeneko.商品名).find()) {
					wrapping=sukeneko.商品名;
					iCommission += Integer.parseInt(sukeneko.単価);
				}
				else if (pNoshi.matcher(sukeneko.商品名).find()) {
					nosi=sukeneko.商品名;
					iCommission += Integer.parseInt(sukeneko.単価);
				}
				break;
			default:
				if (pCoupon.matcher(sukeneko.商品名).find())
					iDiscount +=Integer.parseInt(sukeneko.単価);
			}

		}
		AdditionalColumn additionalColumn = new AdditionalColumn();

		additionalColumn.total = iTotal.toString();
		additionalColumn.commission = iCommission.toString();
		additionalColumn.postage = iPostage.toString();
		additionalColumn.discount = iDiscount.toString();
		additionalColumn.wrapping = wrapping;
		additionalColumn.nosi = nosi;

		additionalColumns.add(additionalColumn);

		return additionalColumns;
	}

	private static List<Sagawa> mainProcess(List<Sukeneko> sukenekos, List<AdditionalColumn>additionalColumns)
	{
		String currentOrder="";
		AdditionalColumn additionalColumn = null;
		int index=0;
		int indexB=1;
		String sTotal=null;
		String sCommission=null;
		String sPostage=null;
		String sDiscount=null;
		String wrapping=null, nosi=null;

		List<Sagawa> sagawas = new ArrayList<Sagawa>();

		for (Sukeneko sukeneko : sukenekos) {

			switch (sukeneko.商品種別){
			case "内訳商品":
			case "代引き手数料":
			case "送料":
				break;
			case "ギフト":
				if ((pWrapping.matcher(sukeneko.商品名).find()) ||
						(pNoshi.matcher(sukeneko.商品名).find()))
					break;
			default:
				if (pCoupon.matcher(sukeneko.商品名).find())
					break;
				if (!(currentOrder.equals(sukeneko.受注番号))) {
					indexB=1;
					additionalColumn = additionalColumns.get(index++);
					currentOrder = sukeneko.受注番号;
					sTotal = additionalColumn.total;
					sCommission = additionalColumn.commission;
					sPostage = additionalColumn.postage;
					sDiscount = additionalColumn.discount;
					wrapping = additionalColumn.wrapping;
					nosi = additionalColumn.nosi;
				}

				String	itemCode = sukeneko.商品コード店舗;
				if (furoshikiSet.matcher(itemCode).find())
					itemCode = itemCode.substring(0,9);

				Sagawa sagawa = new Sagawa();

				sagawa.データ区分 =	sukeneko.データ区分;
				sagawa.受注ルート =	sukeneko.受注ルート;
				sagawa.受注番号 =		sukeneko.受注番号;
				sagawa.注文日 =			sukeneko.注文日;
				sagawa.注文時間 =		sukeneko.注文時間;
				sagawa.注文者名姓 = 		sukeneko.注文者名姓;
				sagawa.注文者名名 = 		sukeneko.注文者名名;
				sagawa.注文者名セイ =sukeneko.注文者名セイ;
				sagawa.注文者名メイ = sukeneko.注文者名メイ;
				sagawa.注文者メールアドレス = sukeneko.注文者メールアドレス;
				sagawa.注文者郵便番号 = sukeneko.注文者郵便番号;
				sagawa.注文者住所都道府県 = sukeneko.注文者住所都道府県;
				sagawa.注文者住所市区町村 = sukeneko.注文者住所市区町村;
				sagawa.注文者住所市区町村以降 = sukeneko.注文者住所市区町村以降;

				sagawa.注文者住所建物名等 = sukeneko.注文者住所建物名等;
				sagawa.注文者会社名 = sukeneko.注文者会社名;
				sagawa.注文者部署名 = sukeneko.注文者部署名;
				sagawa.注文者電話番号 = sukeneko.注文者電話番号;
				sagawa.決済方法 = sukeneko.決済方法;
				sagawa.決済手数料 = sCommission;
				sagawa.ご利用ポイント = sukeneko.ご利用ポイント;
				sagawa.獲得ポイント = sukeneko.獲得ポイント;
				String str = sukeneko.備考注文.replace("\r\n","");
				sagawa.備考注文 = str;
				sagawa.一言メモ注文 = sukeneko.一言メモ注文;
				sagawa.合計請求金額 = sukeneko.合計請求金額;
				sagawa.会員番号自社サイト = sukeneko.会員番号自社サイト;
				sagawa.入金日 = sukeneko.入金日;
				sagawa.登録担当者 = sukeneko.登録担当者;
				sagawa.お届け先区分 = sukeneko.お届け先区分;
				sagawa.お届け先名姓 = sukeneko.お届け先名姓;
				sagawa.お届け先名名 = sukeneko.お届け先名名;
				sagawa.お届け先名セイ = sukeneko.お届け先名セイ;
				sagawa.お届け先名メイ = sukeneko.お届け先名メイ;
				sagawa.お届け先郵便番号 = sukeneko.お届け先郵便番号;
				sagawa.お届け先住所都道府県 = sukeneko.お届け先住所都道府県;
				sagawa.お届け先住所市区町村 = sukeneko.お届け先住所市区町村;
				sagawa.お届け先住所市区町村以降 = sukeneko.お届け先住所市区町村以降;
				sagawa.お届け先住所建物名等 = sukeneko.お届け先住所建物名等;
				sagawa.お届け先会社名 = sukeneko.お届け先会社名;
				sagawa.お届け先部署名 = sukeneko.お届け先部署名;
				sagawa.お届け先電話番号 = sukeneko.お届け先電話番号;
				sagawa.送り主区分 = sukeneko.送り主区分;
				sagawa.送り主名姓 = sukeneko.送り主名姓;
				sagawa.送り主名名 = sukeneko.送り主名名;
				sagawa.送り主名セイ = sukeneko.送り主名セイ;
				sagawa.送り主名メイ = sukeneko.送り主名メイ;
				sagawa.送り主郵便番号 = sukeneko.送り主郵便番号;
				sagawa.送り主住所都道府県 = sukeneko.送り主住所都道府県;
				sagawa.送り主住所市区町村 = sukeneko.送り主住所市区町村;
				sagawa.送り主住所市区町村以降 = sukeneko.送り主住所市区町村以降;
				sagawa.送り主住所建物名等 = sukeneko.送り主住所建物名等;
				sagawa.送り主会社名 = sukeneko.送り主会社名;
				sagawa.送り主部署名 = sukeneko.送り主部署名;
				sagawa.送り主電話番号 = sukeneko.送り主電話番号;
				String strB = sukeneko.備考注文.replace("\r\n","");
				sagawa.備考お届け先 = strB;
				sagawa.一言メモお届け先 = sukeneko.一言メモお届け先;
				sagawa.ギフトメッセージ = sukeneko.ギフトメッセージ;
				sagawa.伝票区分 = sukeneko.伝票区分;
				sagawa.送り状種別 = sukeneko.送り状種別;
				sagawa.伝票番号 = sukeneko.伝票番号;
				sagawa.代引請求金額 = sukeneko.代引請求金額;
				sagawa.温度区分 = sukeneko.温度区分;
				sagawa.お届け指定日 = sukeneko.お届け指定日;
				sagawa.お届け時間帯 = sukeneko.お届け時間帯;
				sagawa.出荷予定日 = sukeneko.出荷予定日;
				sagawa.運送会社システム = sukeneko.運送会社システム;
				sagawa.一言メモ伝票 = sukeneko.一言メモ伝票;
				sagawa.最終ステータス = sukeneko.最終ステータス;
				sagawa.保留ステータス = sukeneko.保留ステータス;
				sagawa.同梱元 = sukeneko.同梱元;
				sagawa.同梱先 = sukeneko.同梱先;
				sagawa.商品区分 = String.valueOf(indexB++);
				sagawa.商品種別 = sukeneko.商品種別;
				sagawa.商品コード店舗 = itemCode;
				sagawa.商品名 = sukeneko.商品名;
				sagawa.個数 = sukeneko.個数;
				sagawa.単価 = sukeneko.単価;
				sagawa.オプション１助ネコ = sukeneko.オプション１助ネコ;
				sagawa.オプション２助ネコ = sukeneko.オプション２助ネコ;
				sagawa.商品コード助ネコ = sukeneko.商品コード助ネコ;
				sagawa.未入金額 = sukeneko.未入金額;
				sagawa.送り状記事欄 = sukeneko.送り状記事欄;
				sagawa.伝票管理番号 = sukeneko.伝票管理番号;
				sagawa.処理ルート = sukeneko.処理ルート;
				sagawa.処理済日 = sukeneko.処理済日;
				sagawa.自社商品コード = sukeneko.自社商品コード;
				sagawa.購入回数 = sukeneko.購入回数;
				sagawa.併用支払い金額 = sukeneko.併用支払い金額;
				sagawa.併用支払い方法名 = sukeneko.併用支払い方法名;
				sagawa.消費税率 = sukeneko.消費税率;
				sagawa.消費税区分 = sukeneko.消費税区分;
				sagawa.利用ポイント内訳税率8 = sukeneko.利用ポイント内訳税率8;
				sagawa.利用ポイント内訳税率10 = sukeneko.利用ポイント内訳税率10;
				sagawa.利用ポイント内訳税率0 = sukeneko.利用ポイント内訳税率0;
				sagawa.請求金額内訳税率8 = sukeneko.利用ポイント内訳税率0;
				sagawa.請求金額内訳税率10 = sukeneko.請求金額内訳税率10;
				sagawa.請求金額内訳税率0 = sukeneko.請求金額内訳税率0;
				sagawa.消費税額内訳税率8 = sukeneko.消費税額内訳税率8;
				sagawa.消費税額内訳税率10 = sukeneko.消費税額内訳税率10;

				sagawa.小計 = sTotal;
				sagawa.送料 = sPostage;
				sagawa.割引 = sDiscount;
				sagawa.ラッピング = wrapping;
				sagawa.のし = nosi;

				sagawas.add(sagawa);

				if (furoshikiSet.matcher(sukeneko.商品コード店舗).find() && sukeneko.商品コード店舗.length() > 9)
					addFuroshiki(sagawas, sukeneko, additionalColumn, indexB);
			}
		}
		return sagawas;
	}

	private static void addFuroshiki(List<Sagawa> sagawas, Sukeneko sukeneko, AdditionalColumn additionalColumn,
			Integer indexB)
	{
		String[][] furoshikiCode = {{"108000011",	"オリジナル風呂敷（砂）"},
									{"108000015",	"オリジナル風呂敷（米）"},
									{"108000014",	"オリジナル風呂敷（星空）"},
									{"108000013",	"オリジナル風呂敷（教会）"},
									{"108000010",	"オリジナル風呂敷（椿）"},
									{"108000012",	"オリジナル風呂敷（海）"}};

		String furoshikiType = "";
		if (sukeneko.商品コード店舗.substring(9,10).equals("-"))
			furoshikiType=sukeneko.商品コード店舗.substring(10,12);
		else
			furoshikiType=sukeneko.商品コード店舗.substring(9,11);

		int ifuroshikiType = Integer.parseInt(furoshikiType);

		setSagawasList(sagawas, sukeneko, additionalColumn, furoshikiCode[ifuroshikiType-1], indexB);

	}

	private static void setSagawasList(List<Sagawa> sagawas, Sukeneko sukeneko, AdditionalColumn additionalColumn,
			String[] furoshikiCode, Integer indexB)
	{
		String sTotal = additionalColumn.total;
		String sCommission = additionalColumn.commission;
		String sPostage = additionalColumn.postage;
		String sDiscount = additionalColumn.discount;
		String wrapping = additionalColumn.wrapping;
		String nosi = additionalColumn.nosi;

		Sagawa sagawa = new Sagawa();

		sagawa.データ区分 =	sukeneko.データ区分;
		sagawa.受注ルート =	sukeneko.受注ルート;
		sagawa.受注番号 =	sukeneko.受注番号;
		sagawa.注文日 =		sukeneko.注文日;
		sagawa.注文時間 =	sukeneko.注文時間;
		sagawa.注文者名姓 = sukeneko.注文者名姓;
		sagawa.注文者名名 = sukeneko.注文者名名;
		sagawa.注文者名セイ =sukeneko.注文者名セイ;
		sagawa.注文者名メイ = sukeneko.注文者名メイ;
		sagawa.注文者メールアドレス = sukeneko.注文者メールアドレス;
		sagawa.注文者郵便番号 = sukeneko.注文者郵便番号;
		sagawa.注文者住所都道府県 = sukeneko.注文者住所都道府県;
		sagawa.注文者住所市区町村 = sukeneko.注文者住所市区町村;
		sagawa.注文者住所市区町村以降 = sukeneko.注文者住所市区町村以降;

		sagawa.注文者住所建物名等 = sukeneko.注文者住所建物名等;
		sagawa.注文者会社名 = sukeneko.注文者会社名;
		sagawa.注文者部署名 = sukeneko.注文者部署名;
		sagawa.注文者電話番号 = sukeneko.注文者電話番号;
		sagawa.決済方法 = sukeneko.決済方法;
		sagawa.決済手数料 = sCommission;
		sagawa.ご利用ポイント = sukeneko.ご利用ポイント;
		sagawa.獲得ポイント = sukeneko.獲得ポイント;
		String str = sukeneko.備考注文.replace("\r\n","");
		sagawa.備考注文 = str;
		sagawa.一言メモ注文 = sukeneko.一言メモ注文;
		sagawa.合計請求金額 = sukeneko.合計請求金額;
		sagawa.会員番号自社サイト = sukeneko.会員番号自社サイト;
		sagawa.入金日 = sukeneko.入金日;
		sagawa.登録担当者 = sukeneko.登録担当者;
		sagawa.お届け先区分 = sukeneko.お届け先区分;
		sagawa.お届け先名姓 = sukeneko.お届け先名姓;
		sagawa.お届け先名名 = sukeneko.お届け先名名;
		sagawa.お届け先名セイ = sukeneko.お届け先名セイ;
		sagawa.お届け先名メイ = sukeneko.お届け先名メイ;
		sagawa.お届け先郵便番号 = sukeneko.お届け先郵便番号;
		sagawa.お届け先住所都道府県 = sukeneko.お届け先住所都道府県;
		sagawa.お届け先住所市区町村 = sukeneko.お届け先住所市区町村;
		sagawa.お届け先住所市区町村以降 = sukeneko.お届け先住所市区町村以降;
		sagawa.お届け先住所建物名等 = sukeneko.お届け先住所建物名等;
		sagawa.お届け先会社名 = sukeneko.お届け先会社名;
		sagawa.お届け先部署名 = sukeneko.お届け先部署名;
		sagawa.お届け先電話番号 = sukeneko.お届け先電話番号;
		sagawa.送り主区分 = sukeneko.送り主区分;
		sagawa.送り主名姓 = sukeneko.送り主名姓;
		sagawa.送り主名名 = sukeneko.送り主名名;
		sagawa.送り主名セイ = sukeneko.送り主名セイ;
		sagawa.送り主名メイ = sukeneko.送り主名メイ;
		sagawa.送り主郵便番号 = sukeneko.送り主郵便番号;
		sagawa.送り主住所都道府県 = sukeneko.送り主住所都道府県;
		sagawa.送り主住所市区町村 = sukeneko.送り主住所市区町村;
		sagawa.送り主住所市区町村以降 = sukeneko.送り主住所市区町村以降;
		sagawa.送り主住所建物名等 = sukeneko.送り主住所建物名等;
		sagawa.送り主会社名 = sukeneko.送り主会社名;
		sagawa.送り主部署名 = sukeneko.送り主部署名;
		sagawa.送り主電話番号 = sukeneko.送り主電話番号;
		String strB = sukeneko.備考注文.replace("\r\n","");
		sagawa.備考お届け先 = strB;
		sagawa.一言メモお届け先 = sukeneko.一言メモお届け先;
		sagawa.ギフトメッセージ = sukeneko.ギフトメッセージ;
		sagawa.伝票区分 = sukeneko.伝票区分;
		sagawa.送り状種別 = sukeneko.送り状種別;
		sagawa.伝票番号 = sukeneko.伝票番号;
		sagawa.代引請求金額 = sukeneko.代引請求金額;
		sagawa.温度区分 = sukeneko.温度区分;
		sagawa.お届け指定日 = sukeneko.お届け指定日;
		sagawa.お届け時間帯 = sukeneko.お届け時間帯;
		sagawa.出荷予定日 = sukeneko.出荷予定日;
		sagawa.運送会社システム = sukeneko.運送会社システム;
		sagawa.一言メモ伝票 = sukeneko.一言メモ伝票;
		sagawa.最終ステータス = sukeneko.最終ステータス;
		sagawa.保留ステータス = sukeneko.保留ステータス;
		sagawa.同梱元 = sukeneko.同梱元;
		sagawa.同梱先 = sukeneko.同梱先;
		sagawa.商品区分 = String.valueOf(indexB);
		sagawa.商品種別 = sukeneko.商品種別;
		sagawa.商品コード店舗 =		furoshikiCode[0];
		sagawa.商品名 = 			furoshikiCode[1];
		sagawa.個数 = sukeneko.個数;
		sagawa.単価 = "0";
		sagawa.オプション１助ネコ = sukeneko.オプション１助ネコ;
		sagawa.オプション２助ネコ = sukeneko.オプション２助ネコ;
		sagawa.商品コード助ネコ = 	furoshikiCode[0];
		sagawa.未入金額 = sukeneko.未入金額;
		sagawa.送り状記事欄 = sukeneko.送り状記事欄;
		sagawa.伝票管理番号 = sukeneko.伝票管理番号;
		sagawa.処理ルート = sukeneko.処理ルート;
		sagawa.処理済日 = sukeneko.処理済日;
		sagawa.自社商品コード = 	furoshikiCode[0];
		sagawa.購入回数 = sukeneko.購入回数;
		sagawa.併用支払い金額 = sukeneko.併用支払い金額;
		sagawa.併用支払い方法名 = sukeneko.併用支払い方法名;
		sagawa.消費税率 = sukeneko.消費税率;
		sagawa.消費税区分 = sukeneko.消費税区分;
		sagawa.利用ポイント内訳税率8 = sukeneko.利用ポイント内訳税率8;
		sagawa.利用ポイント内訳税率10 = sukeneko.利用ポイント内訳税率10;
		sagawa.利用ポイント内訳税率0 = sukeneko.利用ポイント内訳税率0;
		sagawa.請求金額内訳税率8 = sukeneko.利用ポイント内訳税率0;
		sagawa.請求金額内訳税率10 = sukeneko.請求金額内訳税率10;
		sagawa.請求金額内訳税率0 = sukeneko.請求金額内訳税率0;
		sagawa.消費税額内訳税率8 = sukeneko.消費税額内訳税率8;
		sagawa.消費税額内訳税率10 = sukeneko.消費税額内訳税率10;

		sagawa.小計 = sTotal;
		sagawa.送料 = sPostage;
		sagawa.割引 = sDiscount;
		sagawa.ラッピング = wrapping;
		sagawa.のし = nosi;

		sagawas.add(sagawa);
	}
}