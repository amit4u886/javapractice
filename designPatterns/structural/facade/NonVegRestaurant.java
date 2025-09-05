package structural.facade;

public class NonVegRestaurant implements Hotel {

	@Override
	public Menus getMenus() {
		NonVegMenu menu = new NonVegMenu();
		return menu;
	}
	
}
