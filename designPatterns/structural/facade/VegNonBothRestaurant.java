package structural.facade;

public class VegNonBothRestaurant implements Hotel {

	@Override
	public Menus getMenus() {
		Both menu = new Both();
		return menu;
	}

}
