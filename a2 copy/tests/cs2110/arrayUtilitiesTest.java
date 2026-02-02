package cs2110;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class arrayUtilitiesTest {

    @DisplayName("WHEN the inputs to copyRange are negative integers, THEN return false")
    @Test
    void testCopyRangeInvalidInputs() {
        int[] src = new int[]{0, 1, 2, 3, 4};
        int[] dst = new int[]{5, 6, 7, 8, 9, 10, 11};
        int length = 2;

        assertFalse(ArrayUtilities.copyRange(src, -1, dst, 2, length));
        assertFalse(ArrayUtilities.copyRange(src, 1, dst, -2, length));
        assertFalse(ArrayUtilities.copyRange(src, -2, dst, -2, length));
    }

    @DisplayName("WHEN the inputs to copyRange are positive integers less than srcI + length and "
            + "dstI + length, respectively, THEN return true, and the correct portion of src is "
            + "copied to dst")
    @Test
    void testCopyRangeValidInputs() {
        int[] src = new int[]{0, 1, 2, 3, 4};
        int[] dst = new int[]{5, 6, 7, 8, 9, 10, 11};
        int srcI = 1;
        int dstI = 2;
        int length = 2;

        assertTrue(ArrayUtilities.copyRange(src, srcI, dst, dstI, length));
        assertArrayEquals(new int[]{5, 6, 1, 2, 9, 10, 11}, dst);
    }

    @DisplayName("WHEN the inputs to copyRange are valid and the srs and dst arrays are the same "
            + "array, THEN return true and the dst array is changed such that the correct values"
            + "are copied onto a different location")
    @Test
    void testCopyRangeSameArray() {
        int[] src = new int[]{0, 1, 2, 3, 4, 5, 6, 7};
        int length = 3;

        assertTrue(ArrayUtilities.copyRange(src, 1, src, 2, length));
        assertArrayEquals(new int[]{0, 1, 1, 2, 3, 5, 6, 7}, src);

        assertTrue(ArrayUtilities.copyRange(src, 1, src, 1, length));
        assertArrayEquals(new int[]{0, 1, 1, 2, 3, 5, 6, 7}, src);
    }

    @DisplayName("WHEN the copied array has elements with index longer than the length of either"
            + "the src or dst array, THEN return false and the intial arrays remains unchanged")
    @Test
    void testCopyRangeExceedsLength() {
        int[] src = new int[]{0, 1, 2, 3, 4, 5, 6, 7};
        int[] dst = new int[]{0, 1, 2, 3, 4, 5, 6, 7};

        int length = 5;

        assertFalse(ArrayUtilities.copyRange(src, 1, dst, 5, length));
        assertArrayEquals(new int[]{0, 1, 2, 3, 4, 5, 6, 7}, src);
        assertArrayEquals(new int[]{0, 1, 2, 3, 4, 5, 6, 7}, dst);

        assertFalse(ArrayUtilities.copyRange(src, 1, src, 5, length));
        assertArrayEquals(new int[]{0, 1, 2, 3, 4, 5, 6, 7}, src);
    }
}
