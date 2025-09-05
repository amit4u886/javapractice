package behavirol.visitor;

import java.util.ArrayList;
import java.util.List;

public class App {

	public static void main(String[] args) {
		List<ShoppingItem> items = new ArrayList<>();
		items.add(new Table("Desk",20));
		items.add(new Chair("Chari1",30));
		items.add(new Chair("Chair2",40));
		
		double sum=0;
		ShoppingCartVisitor shoppingCart = new ShoppingCart();
		
		for(ShoppingItem shoppingItem : items)
			sum += shoppingItem.accept(shoppingCart);
		
		System.out.println(sum);
	}

}
