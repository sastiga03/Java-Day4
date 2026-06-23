package Exercise;

public class Ex5Main {

    public static void main(String[] args) {

        Payment upi = new UPIPayment();
        upi.makepayment(1500);

        Payment card = new CardPayment();
        card.makepayment(2500);
    }
}