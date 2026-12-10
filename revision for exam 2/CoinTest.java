public class CoinTest {
    public static void main(String[] args) {
        Coin a = new Coin(5);
        System.out.println(a + " " + a.getValue());
        Coin b = Coin.of(2);
        System.out.println(b);
        Coin d = a.doubled();
        System.out.println(a + " " + d + " " + (a == d));
        Coin[] coins = {a, b, d, Coin.of(7)};
        System.out.println("Total: " + Coin.total(coins));
        System.out.println("Biggest: " + Coin.biggest(coins) + " " + (Coin.biggest(coins) == d));
        Coin c = Coin.combine(a, b);
        System.out.println(c + " " + a + " " + b);
    }
}