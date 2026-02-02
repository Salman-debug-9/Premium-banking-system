public class RunMain {
	public static void main(String[] args) {
		Bank bank = new Bank();
		BankUI ui = new BankUI(bank);
		ui.start();
	}
}
