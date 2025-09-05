package structural.facade;

public class VegRestaurant implements Hotel {

	@Override
	public Menus getMenus() {
		VegMenu menu = new VegMenu();
		return menu;
	}

}
