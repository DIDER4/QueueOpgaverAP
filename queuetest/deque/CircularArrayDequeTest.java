package deque;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class CircularArrayDequeTest {

    DequeI deque;

    @BeforeEach
    void setup() {
        deque = new CircularArrayDeque(10);
    }

    @Test
    void canAddFirstAndRemoveFirst() {

        //Act
        deque.addFirst(1);
        deque.addFirst(2);
        deque.addFirst(3);
        deque.addFirst(4);
        deque.addFirst(5);


        //Act & Assert
        assertEquals(5, deque.removeFirst());
        assertEquals(4, deque.removeFirst());
        assertEquals(3, deque.removeFirst());
        assertEquals(2, deque.removeFirst());
        assertEquals(1, deque.removeFirst());

        assertThrows(NoSuchElementException.class, () -> {
            deque.removeFirst();
        });
    }
}