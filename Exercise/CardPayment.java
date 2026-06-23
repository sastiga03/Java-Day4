package Exercise;

public class CardPayment implements Payment {
	public void makepayment(double amount) {
		System.out.println("Payment of"+ amount+" completed  using Card");
	}
}
