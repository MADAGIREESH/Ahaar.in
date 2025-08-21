package ahaar.in.Models;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	
	private Map<Integer, CartItem> mapItems = new HashMap<>();
	
	
	public void addItem(CartItem cartItemPojo) {
		
        int menuId = cartItemPojo.getMenuId();

        if (mapItems.containsKey(menuId)) {
            // If already exists, just update quantity
            CartItem existingItem = mapItems.get(menuId); // are simplly use the menuId//this is used for the key and value menu id is the key and total object is the value
//            existingItem.setQuantity(existingItem.getQuantity() + cartItemPojo.getQuantity());
            
            existingItem.setQuantity(existingItem.getQuantity() + 1);
            
        } else {
        	mapItems.put(menuId, cartItemPojo);
        }
    }
	
	
	
	public void updateItem(int menuId, int quantity) {
        if (mapItems.containsKey(menuId)) {
            CartItem cartItem = mapItems.get(menuId);
            cartItem.setQuantity(quantity);
        }
    }

    public void deleteItem(int menuId) {
    	mapItems.remove(menuId);
    }

    public Map<Integer, CartItem> getItems() {
        return mapItems;
    }

    public void clear() {
    	mapItems.clear();
    }

}
