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

    @DisplayName("WHEN the inputs to copyRange are positive integers < srcI + length and "
            + "dstI + length, respectively, THEN return true and portion of src is copied to dst")
    @Test
    void testCopyRangeValidInputs() {
        int[] src = new int[]{0, 1, 2, 3, 4};
        int[] dst = new int[]{5, 6, 7, 8, 9, 10, 11};
        int srcI = 1;
        int dstI = 2;
        int length = 2;

        assertTrue(ArrayUtilities.copyRange(src, srcI, dst, dstI, length));
        assertArrayEquals(dst, new int[]{5, 6, 1, 2, 8, 9, 10, 11});
    }

    @DisplayName("WHEN the inputs to copyRange are positive integers < srcI + length and "
            + "dstI + length, respectively, THEN return false")
    @Test
    void testCopyRangeValidInputs() {
        int[] src = new int[]{0, 1, 2, 3, 4};
        int[] dst = new int[]{5, 6, 7, 8, 9, 10, 11};
        int srcI = 1;
        int dstI = 2;
        int length = 2;

        assertTrue(ArrayUtilities.copyRange(src, srcI, dst, dstI, length));
    }


}
