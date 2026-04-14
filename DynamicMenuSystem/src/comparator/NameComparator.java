package comparator;

import java.util.Comparator;
import model.MenuItem;

public class NameComparator implements Comparator<MenuItem> {
    public int compare(MenuItem a, MenuItem b) {
        return a.getName().compareTo(b.getName());
    }
}