/**
 * 会社ID、会社名、住所を表示するプログラム.
 */
public class ConpanyMain {

	/**
	 * main.
	 */
	public static void main(String[] args) {
		int id = 22;
		String name = "ほのぼの物産";
		String address = "東京都新宿区百人町XX";
		
		Company company = new Company(id, name, address);
		
		System.out.println("会社ID" + company.getId() + "は、" + company.getName() + "です。");
		System.out.println(company.getName() + "の住所は、" + company.getAddress() + "です。");		
	}
}
