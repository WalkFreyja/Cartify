import java.util.ArrayList;
import java.util.List;

public class Cart implements Payable {

    private List<CartItem> items;

    public Cart() {
        items = new ArrayList<>();
    }

    public void addItem(CartItem item) {
        items.add(item);
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    public List<CartItem> getItems() {
        return items;
    }

    @Override
    public double calculateTotal() {

        double total = 0;

        for(CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }
}