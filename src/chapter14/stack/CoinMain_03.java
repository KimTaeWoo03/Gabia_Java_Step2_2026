package chapter14.stack;

import java.util.Stack;

public class CoinMain_03 {
	public static void main(String[] args) {

		Stack<Coin> coinBox = new Stack<Coin>();

		coinBox.push(new Coin(350000));
		coinBox.push(new Coin(150000));
		coinBox.push(new Coin(3650000));
		coinBox.push(new Coin(350000));
		coinBox.push(new Coin(240000));
		coinBox.push(new Coin(870000));

		// System.out.println(!coinBox.isEmpty());

		while (!coinBox.isEmpty()) {
			Coin coin = coinBox.pop();
			System.out.println("꺼내 온 돈: " + coin.getValue());
		}

	}
}
