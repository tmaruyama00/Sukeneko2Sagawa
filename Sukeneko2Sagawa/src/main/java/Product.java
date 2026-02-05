import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Product {

	String code;
	String name;
	String price;
	String pcs;
	String total;

	protected static List<Product> getProduct(String category, String code) {
		List<Product> products = new ArrayList<Product>();

		ObjectMapper mapper = new ObjectMapper();
		JsonNode root = null;
		try {
			root = mapper.readTree(new File("product.json"));
		} catch (IOException e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}

		for (JsonNode cate : root.get(category)) {
			for (JsonNode cd : cate.get(code)) {
				Product product = new Product();
				product.code = cd.get("code").asText();
				product.name = cd.get("name").asText();
				product.price = Integer.toString(cd.get("price").asInt());
				product.pcs = Integer.toString(cd.get("pcs").asInt());
				product.total = Integer.toString(cd.get("total").asInt());
				products.add(product);
			}
		}

		return products;
	}
}
