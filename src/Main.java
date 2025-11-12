
	public class Main {
	    public static void main(String[] args) {
	        Inventory inventory = new Inventory();
	        inventory.addProduct(new Product(1, "Pen", 10, 5.0));
	        inventory.addProduct(new Product(2, "Notebook", 5, 30.0));
	        inventory.showInventory();
	    }
	}


