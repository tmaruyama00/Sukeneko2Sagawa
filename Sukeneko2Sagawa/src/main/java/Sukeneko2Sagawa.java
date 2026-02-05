import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import com.orangesignal.csv.CsvConfig;
import com.orangesignal.csv.manager.CsvManager;
import com.orangesignal.csv.manager.CsvManagerFactory;

/**
 * @author tmaruyama
 *
 */
public class Sukeneko2Sagawa {

	/**
	 * @param args
	 */
	@SuppressWarnings("unchecked")
	public static void main(String[] args) {


		String target = null;
		if (args.length >= 1 && (1 <= Integer.valueOf(args[0]) && Integer.valueOf(args[0]) <= 4)) {
			target = args[0];
		} else {
			Scanner scan = null;
			do {
				System.out.println("Enter 1: 助ネコ2佐川, 2: 助ネコ2佐川ゆうパケット, 3: 佐川2助ネコ, 4: クラダシ2佐川");
				scan = new Scanner(System.in);
				target = scan.next();
			} while (Integer.valueOf(target) < 1 || 4 < Integer.valueOf(target));
			scan.close();
		}

		CsvConfig cfg = new CsvConfig(',', '"', '"');
		cfg.setIgnoreEmptyLines(true);

		CsvManager csvManager = CsvManagerFactory.newCsvManager().config(cfg);

		List<Sagawa> sagawas = null;
		List<SagawaYuPacket> sagawayupackets = null;
		List<Sukeneko> sukenekos = null;
		List<? extends Malls> malls = null;
		/*
		 * Read order csv file to associate with Sukeneko list
		 */
		String inputFile = null, type = null;
		try {
			switch (target) {
			case "1": // 助ネコ2佐川
				inputFile = (args.length == 2 ? args[1] : "sagawa.csv");
				Utility.adjustHeader(0, inputFile, "sagawa.csv");
				malls = csvManager.load(Sukeneko.class).from(new File("sagawa.csv"), "Windows-31J");
				sagawas = Sukenekos.toSagawas((List<Sukeneko>) malls);
				type = "SG";
				break;
			case "2": // 助ネコ2佐川ゆうパケット
				inputFile = (args.length == 2 ? args[1] : "sagawayupacket.csv");
				Utility.adjustHeader(0, inputFile, "sagawayupacket.csv");
				malls = csvManager.load(Sukeneko.class).from(new File("sagawayupacket.csv"), "Windows-31J");
				sagawayupackets = SagawaYuPackets.toSagawaYuPackets((List<Sukeneko>) malls);
				type = "YP";
				break;
			case "3": // 佐川2助ネコ
				inputFile = (args.length == 2 ? args[1] : "sukeneko.csv");
				Utility.adjustHeader(1, inputFile, "sukeneko.csv");
				malls = csvManager.load(SagawaB.class).from(new File("sukeneko.csv"), "Windows-31J");
				sukenekos = SagawaBs.toSukenekos((List<SagawaB>) malls);
				type = "GS";
			case "4": // クラダシ2佐川
				inputFile = (args.length == 2 ? args[1] : "kuradashi.csv");
				Utility.adjustHeader(4, inputFile, "kuradashi.csv");
				malls = csvManager.load(Kuradashi.class).from(new File("kuradashi.csv"), "Windows-31J");
				sagawas = Kuradashis.toSagawas((List<Kuradashi>) malls);
				type = "KD";
				break;
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		// System.err.println("Target: " + target + ", File name: " + inputFile);
		/*
		 * Write csv file
		 */
		String timestamp = Utility.getTimestamp();
		String outputFile = "";
		outputFile = "sagawa" + type + timestamp + ".csv";

		try {
			switch (target) {
			case "1": // 助ネコ2佐川
				csvManager.save(sagawas, Sagawa.class).to(new File(outputFile), "Windows-31J");
				break;
			case "2": // 助ネコ2佐川ゆうパケット
				csvManager.save(sagawayupackets, SagawaYuPacket.class).to(new File(outputFile), "Windows-31J");
				break;
			case "3": // 佐川2助ネコ
				csvManager.save(sukenekos, Sukeneko.class).to(new File(outputFile), "Windows-31J");
				break;
			case "4": // クラダシ2佐川
				csvManager.save(sagawas, Sagawa.class).to(new File(outputFile), "Windows-31J");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		/*
		 * ヘッダーを追加
		 */
		int index = 3;
		if (target.contentEquals("2")) index = 2;
		Utility.adjustHeader(index, outputFile, outputFile);
	}
};
