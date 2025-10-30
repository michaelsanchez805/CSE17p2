public class ComparatorByFirst<E1 extends Comparable<E1>, E2> implements java.util.Comparator<Pair<E1, E2>> {
    /**
     * compare method
     * @param p1 the first pair being compared
     * @param p2 the second pair being compared
     * @return a negative integer, zero, or a positive integer as the first argument is less than, equal to, or greater than the second.
     * @override compare(Pair<E1,E2>, Pair<E1,E2>) from interface Comparator
     */
    public int compare(Pair<E1, E2> pair1, Pair<E1, E2> pair2){
        E1 p1First = pair1.getFirst();
        E1 p2First = pair2.getFirst();
        return p1First.compareTo(p2First);
    }
}