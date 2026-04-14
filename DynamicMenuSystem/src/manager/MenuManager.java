package manager;

import model.MenuItem;
import comparator.NameComparator;
import java.util.Arrays;

public class MenuManager {
    private MenuItem[] items = new MenuItem[10];
    private int count = 0;

    public void addItem(MenuItem item) {
        if (count < items.length) {
            items[count++] = item;
        } else {
            System.out.println("Menu full!");
        }
    }

    public void showMenu() {
        for (int i = 0; i < count; i++) {
            items[i].display();
        }
    }

    public void sortByPrice() {
        Arrays.sort(items, 0, count);
    }

    public void sortByName() {
        Arrays.sort(items, 0, count, new NameComparator());
    }
}