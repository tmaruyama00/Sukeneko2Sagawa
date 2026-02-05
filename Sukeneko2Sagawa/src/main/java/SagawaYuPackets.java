import java.util.ArrayList;
import java.util.List;

public class SagawaYuPackets {

	protected static List<SagawaYuPacket> toSagawaYuPackets(List<Sukeneko> sukenekos) {

		List<SagawaYuPacket> sagawaYuPackets = new ArrayList<SagawaYuPacket>();

		for (Sukeneko sukeneko : sukenekos) {
			SagawaYuPacket sagawayupacket = new SagawaYuPacket();

			sagawayupacket.OrderName =		sukeneko.受注番号;
			sagawayupacket.Date =			sukeneko.注文日;
			sagawayupacket.RecipientFirstName = 		sukeneko.お届け先名名;
			sagawayupacket.RecipientLastName = 		sukeneko.お届け先名姓;
			sagawayupacket.RecipientCompany = sukeneko.お届け先会社名;
			sagawayupacket.RecipientPhone = sukeneko.お届け先電話番号;
			sagawayupacket.RecipientMail = "";
			sagawayupacket.RecipientCountryCode = "JP";
			sagawayupacket.RecipientZIP = sukeneko.お届け先郵便番号;
			sagawayupacket.RecipientProvince = sukeneko.お届け先住所都道府県;
			sagawayupacket.RecipientAddress1 = sukeneko.お届け先住所市区町村;
			sagawayupacket.RecipientAddress2 = sukeneko.お届け先住所市区町村以降;
			sagawayupacket.RecipientAddress3 = sukeneko.お届け先住所建物名等;
			sagawayupacket.ProductDescription = sukeneko.商品名;
			sagawayupacket.ProductQuantity = sukeneko.個数;
			sagawayupacket.ProductPrice = sukeneko.単価;
			sagawayupacket.CurrencyCode = "JPY";

			sagawaYuPackets.add(sagawayupacket);
		}
		return sagawaYuPackets;
	}

}
