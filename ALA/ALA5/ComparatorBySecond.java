import java.util.Comparator;

public class ComparatorBySecond<E1, E2 extends Comparable<E2>> implements java.util.Comparator<Pair<E1, E2>> {
    /**
     * compare method
     * @param p1 the first pair being compared
     * @param p2 the second pair being compared
     * @return a negative integer, zero, or a positive integer as the second argument is less than, equal to, or greater than the first.
     * @override compare(Pair<E1,E2>, Pair<E1,E2>) from interface Comparator
     */
    public int compare(Pair<E1, E2> pair1, Pair<E1, E2> pair2){
        E2 p1Second = pair1.getSecond();
        E2 p2Second = pair2.getSecond();
        return p1Second.compareTo(p2Second);
    }
}