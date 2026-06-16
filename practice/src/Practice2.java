/**
 * A, B, C, Dを表示するコード.
 */
public class Practice2 {
	/**
	 * 本文.
	 */
	public static void main(String[] args) {
		String[] alf = new String[] {"A", "B", "C", "D", ""};
		int[] order = new int[] {0, 1, 4, 2, 3};
		for (int i = 0; i < order.length; i++) {
			System.out.println(alf[order[i]]);
		}
	}

}
