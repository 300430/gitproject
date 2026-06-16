/**
 * Companyクラス.
 */
public class Goods {
	private int id;
	private String name;
	private int price;

	/**
	 * 定義.
	 */
	public Goods(int id, String name, int price) {
		this.id = id;
		this.name = name;
		this.price = price;
	}
	/**
	 * 画面出力するコード.
	 */
	
	public void showGoods(int id, String name, int price) {
		System.out.println("id : " + this.id);
		System.out.println("name : " + this.name);
		System.out.println("price : " + this.price);
	}
}
