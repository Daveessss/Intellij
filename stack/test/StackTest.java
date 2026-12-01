import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StackTest {

    @Test
    public void testThatStackCanPushAndPop() {

        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
    }

    @Test
    public void testThatStackIsEmptyByDefault() {

        Stack stack = new Stack();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    public void testThatPeekDoesNotRemoveItem() {

        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.peek());
        assertEquals(2, stack.size());
    }

    @Test
    public void testThatPopReducesSize() {

        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);

        stack.pop();

        assertEquals(1, stack.size());
    }

    @Test
    public void testThatPopFromEmptyStackThrowsException() {

        Stack stack = new Stack();

        assertThrows(
                IllegalStateException.class,
                () -> stack.pop()
        );
    }
}