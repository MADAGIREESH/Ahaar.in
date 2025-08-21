package ahaar.in.Models;

public class CartItem {
	
	int menuId;
	String name;
	float price;
	int quantity;
	String image;
	
	
	public CartItem() {
	}

	public CartItem(int menuId, String name, float price, int quantity, String image) {
		this.menuId = menuId;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		this.image = image;
	}

	public int getMenuId() {
		return menuId;
	}

	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	@Override
	public String toString() {
		return "CartItem [menuId=" + menuId + ", name=" + name + ", price=" + price + ", quantity=" + quantity
				+ ", image=" + image + "]";
	}
	
	
	
}
