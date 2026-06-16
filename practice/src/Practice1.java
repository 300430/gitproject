/**
 * ■□を表示するコード.
 */
public class Practice1 {
	/**
	 * 本文.
	 */
	public static void main(String[] args) {
		String[] box = new String[] {"■", "□"};
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 9; j++) {
				if ((i + j) % 2 == 0) {
					System.out.print(box[0]);
				} else {
					System.out.print(box[1]);
				}
				if (j == 8) {
					System.out.println("");
				}
			}
		}
	}
}
