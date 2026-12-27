// Name: Princess Archer | ID: 22437810 | Q1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet w1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet w2 = new MoMoWallet("Kojo Mensah", "0209876543", "4321");

        System.out.println("Valid deposit: " + w1.deposit(2000));
        System.out.println("Invalid deposit: " + w1.deposit(-50));
        System.out.println("Wrong PIN withdraw: " + w1.withdraw(100, "0000"));
        System.out.println("Valid withdraw: " + w1.withdraw(500, "1234"));
        System.out.println("Transfer: " + w1.transfer(w2, 400, "1234"));
        System.out.println("Over-balance withdraw: " + w1.withdraw(99999, "1234"));
        System.out.println("Daily limit break: " + w1.withdraw(5000, "1234"));
        System.out.println("PIN change: " + w1.changePin("1234", "9999"));

        try {
            new MoMoWallet("Bad", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println(w1);
        System.out.println(w2);
    }
}