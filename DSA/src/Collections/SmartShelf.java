package Collections;

import java.util.Iterator;

public class SmartShelf implements Iterable<String>{

    private String[] books = {"Java Basics", "Clean Code", "Design Patterns"};

    @Override
    public Iterator<String> iterator() {
        return new ShelfIterator();
    }

    private class ShelfIterator implements Iterator<String> {
        private int cursor = 0; // Where we are right now

        @Override
        public boolean hasNext() {
            return cursor < books.length;
        }

        @Override
        public String next() {
            // Grab the current book, increment cursor, then return
            return books[cursor++];
        }
    }

    public static void main(String[] args) {
        SmartShelf shelf = new SmartShelf();

        // Now we can use the enhanced for-loop!
        for (String book : shelf) {
            System.out.println("Reading: " + book);
        }
    }

}
