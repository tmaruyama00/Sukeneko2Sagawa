import com.orangesignal.csv.annotation.CsvColumn;
import com.orangesignal.csv.annotation.CsvEntity;

@CsvEntity(header = false)

public class SagawaYuPacket extends Malls {

	/*
		OrderName, Date, RecipientFirstName, RecipientLastName, RecipientCompany, RecipientPhone, RecipientMail,
		RecipientCountryCode, RecipientZIP, RecipientProvince, RecipientAddress1, RecipientAddress2,
		RecipientAddress3, ProductDescription, ProductQuantity, ProductPrice, CurrencyCode
	 */

	@CsvColumn(position = 0)
	public String OrderName;

	@CsvColumn(position = 1)
	public String Date;

	@CsvColumn(position = 2)
	public String RecipientFirstName;

	@CsvColumn(position = 3)
	public String RecipientLastName;

	@CsvColumn(position = 4)
	public String RecipientCompany;

	@CsvColumn(position = 5)
	public String RecipientPhone;

	@CsvColumn(position = 6)
	public String RecipientMail;

	@CsvColumn(position = 7)
	public String RecipientCountryCode;

	@CsvColumn(position = 8)
	public String RecipientZIP;

	@CsvColumn(position = 9)
	public String RecipientProvince;

	@CsvColumn(position = 10)
	public String RecipientAddress1;

	@CsvColumn(position = 11)
	public String RecipientAddress2;

	@CsvColumn(position = 12)
	public String RecipientAddress3;

	@CsvColumn(position = 13)
	public String ProductDescription;

	@CsvColumn(position = 14)
	public String ProductQuantity;

	@CsvColumn(position = 15)
	public String ProductPrice;

	@CsvColumn(position = 16)
	public String CurrencyCode;
}
