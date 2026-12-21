package ConsoleApplication;

class Bookmyshow {

	int toal_tickets = 10;

	public synchronized void BookMyTickes(String name, int tickets) {
		if (toal_tickets > tickets) {
			toal_tickets = toal_tickets - tickets;
			System.out.println("your tickes are booked  sucssfully mr :" + name);
			System.out.println(" your tpotal tickes are :" + tickets);
			System.out.println("your available tickwrts are :" + toal_tickets);
		} else {
			System.out.println(" tickeTs are sold out :");
			System.out.println("available tickets are :" + toal_tickets);
		}

	}

}

class Customer extends Thread {
	Bookmyshow bms;
	String customername;
	int tickets;

	public Customer(Bookmyshow bms, String customername, int tickets) {
		this.bms = bms;
		this.customername = customername;
		this.tickets = tickets;
	}

	public void run() {
		bms.BookMyTickes(customername, tickets);

	}

	public class BookMyShow {

		public static void main(String[] args) {
			 Bookmyshow bms = new  Bookmyshow();
			 
			 Customer c1 = new  Customer(bms, "rakhii", 5);
			 c1.start();

		}

	}
}
