/**
 * GoodsMain.
 */
public class GoodsMain {
	/**
	 * 定義.
	 */
	public static void main(String[] args) {
		int id = 32;
		String name = "お茶";
		int price = 120;
		
		Goods goods = new Goods(id, name, price);
		
		goods.showGoods(id, name, price);
	}
}

