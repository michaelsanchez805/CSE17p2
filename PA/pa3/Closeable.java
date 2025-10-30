/**
 * Interface that has the method to determine if whatever object can be closed
 */
interface Closeable {
    /**
     * Method to be implemented in other classes to determine if the object is closeable
     * @return true if it can be closed, false if not
     */
    boolean isCloseable();
}
