package entity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
interface Identityfiable {
    String getId();
}

public class ProductDatabase {
    static class productManager<T extends Identityfiable> {
        private List<T> database = new ArrayList<>();
        public void add(T item) {
            database.add(item);
        }
        public T findById(String id) {
            for(T item : database) if(item.getId().equalsIgnoreCase(id)) return item;
            return null;
        }
        public boolean removeById(String id) {
            Iterator<T> it = database.iterator();
            while (it.hasNext()) {
                T t = it.next();
                if (t.getId().equalsIgnoreCase(id)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }
    }
}
