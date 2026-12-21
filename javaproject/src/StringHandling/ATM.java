package StringHandling ;

public class ATM {

	private String name;
	private int accno;
	private int pin;
	private int balance;

	public ATM(String name, int accno, int pin, int balance) {

		this.accno = accno;
		this.balance = balance;
		this.name = name;
		this.pin = pin;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAccno() {
		return accno;
	}

	public void setAccno(int accno) {
		this.accno = accno;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	public static void main(String[] args) {

	}

}
