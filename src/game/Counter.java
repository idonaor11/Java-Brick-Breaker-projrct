package game;

/**
 * Counter class that keeps track of the number of remained blocks to the Game class.
 * Counter is a simple class that is used for counting things.
 */
public class Counter {
    private int counter;

    /**
     * initial the counter value.
     * @param counter initial value.
     */
    public Counter(int counter) {
        this.counter = counter;
    }

    /**
     * Add number to current count.
     * @param number to add to the counter value.
     */
    public void increase(int number) {
        counter = counter + number;
    }

    /**
     * Subtract number from current count.
     * @param number the number to subtract from count.
     */
    public void decrease(int number) {
        counter = counter - number;
    }

    /**
     * Get current count.
     * @return count.
      */
    public int getValue() {
        return counter;
    }
}
