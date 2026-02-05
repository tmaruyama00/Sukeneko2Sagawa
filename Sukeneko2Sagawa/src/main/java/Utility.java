import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.regex.Pattern;

public class Utility {
	static Pattern patternPref = Pattern.compile("((?<=東京都)|(?<=府)|(?<=道)|(?<=県))");
																				// 東京都,府,道,県を含む正規表現
	static Pattern patternPrefecture = Pattern.compile("(?<=都|道|府|県)");	// 都道府県の正規表現

	protected static String[] splitPrefecture(String address) {		// "長崎県五島市吉久木町" の分割結果は
		String[] addrArray = patternPrefecture.split(address, 2);	// "長崎県“, ”五島市吉久木町" となる
		return addrArray;
	}

	static Pattern patternSpace = Pattern.compile("　|\\s");				// 半角もしくは全角スペースの正規表現

	static Pattern patternSpecialCity = Pattern.compile( 				// 「市」を含む市,郡名の正規表現
			"((?<=市川市)|(?<=市原市)|(?<=四日市市)|(?<=野々市市)|(?<=廿日市市)|(?<=余市郡)|(?<=都城市))");
	static Pattern patternTokyoCity = Pattern.compile("(?<=[市区郡村])"); 	// 東京:	市区群を含む正規表現
	static Pattern patternExTokyoCity = Pattern.compile("(?<=[市郡])"); 	// 東京以外:	市群を含む正規表現

	protected static String[] getAddress(String prefecture, String address) {

		String[] addrArray = patternSpecialCity.split(address, 2);
		if (!patternSpecialCity.matcher(address).find()) {
			Pattern patternCity = "東京都".equals(prefecture.trim()) ? patternTokyoCity : patternExTokyoCity;
			addrArray = patternCity.split(address, 2);
		}
		String[] addrArray2 = new String[2];
		addrArray2[0] = addrArray[0];
		addrArray2[1] = addrArray[1].replaceAll("^[\\s　]*", "").replaceAll("[\\s　]*$", ""); /* 半角,全角スペースのトリム */

		return addrArray2;
	}

	protected static String getTimestamp() {
        return new SimpleDateFormat("YYMMddHHmmss").format(new Timestamp(System.currentTimeMillis()));
    }

	protected static String getTimestamp2() {
        return new SimpleDateFormat("HH:mm:ss").format(new Timestamp(System.currentTimeMillis()));
    }

	protected static String getDatestamp() {
        return new SimpleDateFormat("yyyy/MM/dd").format(new Timestamp(System.currentTimeMillis()));
    }

	protected static String changeDateFormat(String dateString) {
		DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("yyyyMMdd");
		DateTimeFormatter dtf2 = DateTimeFormatter.ofPattern("y/M/d");

		LocalDate ld = LocalDate.parse(dateString, dtf1);
		return (dtf2.format(ld));
	}

	protected static String changeDateFormat2(String dateString) {
		DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		DateTimeFormatter dtf2 = DateTimeFormatter.ofPattern("y/M/d");

		LocalDate ld = LocalDate.parse(dateString, dtf1);
		return (dtf2.format(ld));
	}

	protected static String digtitString(Integer digit, String sdata) {
		Integer idata = Integer.parseInt(sdata);
		String result = null;
		switch (digit) {
		case 3:
			result = String.format("%03d", idata);
			break;
		case 4:
			result = String.format("%04d", idata);
			break;
		}

		return result;
	}

	protected static String getTomorrow() {
		//日時を格納するためのDateクラスを宣言(現在時刻)
	    Date date = new Date();

	    Calendar calendar = Calendar.getInstance();
	    calendar.setTime(date);

	    //Date型の持つ日時の1日後
	    calendar.add(Calendar.DAY_OF_MONTH, 1);
	    date = calendar.getTime();


	    return new SimpleDateFormat("yyyy/MM/dd").format(date);
	}

	protected static void adjustHeader(int target, String inputFile, String outputFile) {
		String[] header = {
			/*
			 * 助ネコ CSV の括弧なしヘッダー
			 */
			"データ区分,受注ルート,受注番号,注文日,注文時間,注文者名姓,注文者名名,注文者名セイ,注文者名メイ,"
			+ "注文者メールアドレス,注文者郵便番号,注文者住所都道府県,注文者住所市区町村,注文者住所市区町村以降,"
			+ "注文者住所建物名等,注文者会社名,注文者部署名,注文者電話番号,決済方法,決済手数料,ご利用ポイント,"
			+ "獲得ポイント,備考注文,一言メモ注文,合計請求金額,会員番号自社サイト,入金日,登録担当者,"
			+ "お届け先区分,お届け先名姓,お届け先名名,お届け先名セイ,お届け先名メイ,お届け先郵便番号,"
			+ "お届け先住所都道府県,お届け先住所市区町村,お届け先住所市区町村以降,お届け先住所建物名等,"
			+ "お届け先会社名,お届け先部署名,お届け先電話番号,送り主区分,送り主名姓,送り主名名,送り主名セイ,"
			+ "送り主名メイ,送り主郵便番号,送り主住所都道府県,送り主住所市区町村,送り主住所市区町村以降,"
			+ "送り主住所建物名等,送り主会社名,送り主部署名,送り主電話番号,備考お届け先,一言メモお届け先,ギフトメッセージ,"
			+ "伝票区分,送り状種別,伝票番号,代引請求金額,温度区分,お届け指定日,お届け時間帯,出荷予定日,運送会社システム,"
			+ "一言メモ伝票,最終ステータス,保留ステータス,同梱元,同梱先,商品区分,商品種別,商品コード店舗,商品名,"
			+ "個数,単価,オプション１助ネコ,オプション２助ネコ,商品コード助ネコ,未入金額,送り状記事欄,伝票管理番号,"
			+ "処理ルート,処理済日,自社商品コード,購入回数,併用支払い金額,併用支払い方法名,消費税率,消費税区分,"
			+ "利用ポイント内訳税率8,利用ポイント内訳税率10,利用ポイント内訳税率0,請求金額内訳税率8,"
			+ "請求金額内訳税率10,請求金額内訳税率0,消費税額内訳税率8,消費税額内訳税率10",
			/*
			 * 佐川出荷状況照会の内部処理用（括弧なし）ヘッダー
			 */
			"出荷状況,伝票種別,受注番号,No,出荷予定日,出荷日,商品コード,商品名称,サイズ,カラー,出荷予定数,出荷数,"
			+ "納品書番号ＣＤ有り,納品書番号ＣＤ無し,問合わせ番号,出荷指示番号,出荷先コード,出荷先名,倉庫コード,"
			+ "事業部ブランド,上代,金額,発注番号,個口数,運送会社,便種",
			/*
			 * 佐川ゆうパケットヘッダー
			 */
			"OrderName,Date,RecipientFirstName,RecipientLastName,RecipientCompany,RecipientPhone,RecipientMail,"
			+"RecipientCountryCode,RecipientZIP,RecipientProvince,RecipientAddress1,RecipientAddress2,"
			+"RecipientAddress3,ProductDescription,ProductQuantity,ProductPrice,CurrencyCode",
			/*
			 * 助ネコ CSV の括弧有りヘッダー
			 */
			"データ区分,受注ルート,受注番号,注文日,注文時間,注文者名（姓）,注文者名（名）,注文者名（セイ）,注文者名（メイ）,"
			+ "注文者メールアドレス,注文者郵便番号,注文者住所（都道府県）,注文者住所（市区町村）,注文者住所（市区町村以降）,"
			+ "注文者住所（建物名等）,注文者会社名,注文者部署名,注文者電話番号,決済方法,決済手数料,ご利用ポイント,"
			+ "獲得ポイント,備考（注文）,一言メモ（注文）,合計請求金額,会員番号（自社サイト）,入金日,登録担当者,"
			+ "お届け先区分,お届け先名（姓）,お届け先名（名）,お届け先名（セイ）,お届け先名（メイ）,お届け先郵便番号,"
			+ "お届け先住所（都道府県）,お届け先住所（市区町村）,お届け先住所（市区町村以降）,お届け先住所（建物名等）,"
			+ "お届け先会社名,お届け先部署名,お届け先電話番号,送り主区分,送り主名（姓）,送り主名（名）,送り主名（セイ）,"
			+ "送り主名（メイ）,送り主郵便番号,送り主住所（都道府県）,送り主住所（市区町村）,送り主住所（市区町村以降）,"
			+ "送り主住所（建物名等）,送り主会社名,送り主部署名,送り主電話番号,備考（お届け先）,一言メモ（お届け先）,ギフトメッセージ,"
			+ "伝票区分,送り状種別,伝票番号,代引請求金額,温度区分,お届け指定日,お届け時間帯,出荷予定日,運送会社システム,"
			+ "一言メモ（伝票）,最終ステータス,保留ステータス,同梱元,同梱先,商品区分,商品種別,商品コード（店舗）,商品名,"
			+ "個数,単価,オプション１（助ネコ）,オプション２（助ネコ）,商品コード（助ネコ）,未入金額,送り状記事欄,伝票管理番号,"
			+ "処理ルート,処理済日,自社商品コード,購入回数,併用支払い金額,併用支払い方法名,消費税率,消費税区分,"
			+ "利用ポイント内訳（税率8%）,利用ポイント内訳（税率10%）,利用ポイント内訳（税率0%）,請求金額内訳（税率8%）,"
			+ "請求金額内訳（税率10%）,請求金額内訳（税率0%）,消費税額内訳（税率8%）,消費税額内訳（税率10%）,"
			+ "小計,送料,割引,ラッピング,のし",
			/*
			 * くらだしの内部処理用（括弧なし）ヘッダー
			 */
			"出荷ID,商品名,配送先_お名前姓,配送先_お名前名,配送先_郵便番号,配送先_都道府県名称,配送先_住所1,配送先_住所2,"
			+ "配送先_TEL,クラダシ電話番号,クラダシ郵便番号,クラダシ住所,クラダシ名,送り主,お名前姓,お名前名,個数,会社名,"
			+ "お問い合わせ番号,出荷日"
		};

		try {
			File iFile = new File(inputFile);

			String format = "SHIFT_JIS";

			BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(iFile), format));
			ArrayList<String> strArray = new ArrayList<String>();

			String s;
			while ((s = br.readLine()) != null)
				strArray.add(s);
			br.close();

			if (target == 2)
				format = "UTF-8";

			File oFile = new File(outputFile);
			BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(oFile), format));

			boolean flag = true;
			for (String str: strArray) {
				if (flag) {
					bw.write(header[target]);
					flag = false;
				} else {
 					/*
 					 * if (pComma.matcher(str).find() && pOtherThanComma.matcher(str).find())
 					 */
					bw.write(str);
				}
				bw.newLine();
			}
			bw.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
