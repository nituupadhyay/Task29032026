package task29032026;

public class Product implements Taxable{
	private int pid;
	private String price;
	private double quantity;
	
	double unitPrice = 20.00;
	
	public Product() {
		super();
	}

	public Product(int pid, String price, double quantity) {
		super();
		this.pid = pid;
		this.price = price;
		this.quantity = quantity;
	}
	
	@Override
	public void calTax(double income) {
		// TODO Auto-generated method stub
		double taxAmount = unitPrice * salesTax;
		System.out.println("taxAmount = " + taxAmount);
	}
}
