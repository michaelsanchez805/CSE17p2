import java.util.ArrayList;

/**
 * Implementation of the Repository interface using an ArrayList of Pair<ID, T>.
 * @param <ID> the type of the identifier
 * @param <T> the type of the stored objects
 */
public class ListRepository<ID, T> implements Repository<ID, T> {
    private ArrayList<Pair<ID, T>> data;

    /** Constructor: initializes an empty list. */
    public ListRepository() {
        data = new ArrayList<>();
    }

    /** 
     * O(n)
     * Finds an item by its ID.
     */
    @Override
    public T find(ID id) {
        for (Pair<ID, T> p : data) {
            if (p.getFirst().equals(id)) return p.getSecond();
        }
        return null;
    }

    /** 
     * O(n)
     * Adds a new item if the ID does not already exist.
     */
    @Override
    public boolean add(ID id, T item) {
        if (find(id) != null) return false;
        data.add(new Pair<>(id, item));
        return true;
    }

    /** 
     * O(n)
     * Removes an item by ID.
     */
    @Override
    public T remove(ID id) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getFirst().equals(id)) {
                T removed = data.get(i).getSecond();
                data.remove(i);
                return removed;
            }
        }
        return null;
    }

    /** 
     * O(1)
     * Returns total number of stored items.
     */
    @Override
    public int count() {
        return data.size();
    }

    /** 
     * O(n)
     * Returns a shallow copy of all items.
     */
    @Override
    public ArrayList<T> all() {
        ArrayList<T> list = new ArrayList<>();
        for (Pair<ID, T> p : data) list.add(p.getSecond());
        return list;
    }
}
