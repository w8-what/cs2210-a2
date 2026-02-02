package cs2110;

/**
 * Contains utility methods for copying an array range to another array range (potentially within
 * the same array).
 */
public class ArrayUtilities {
    /**
     * Returns false if srcStart + length >= src.length() and dstStart + length >= dst.length
     * Additionally, return false if srcStart and dstStart are negative integers. Otherwise,
     * return true. Copies the elements in src array from index srcStart to index srcStart +
     * length to the dst array from elements dstStart to dstStart + length only if the method
     * returns true. Otherwise, the initial arrays are left unchanged.
     */
    static boolean copyRange(int[] src, int srcStart, int[] dst, int dstStart, int length) {
        if (srcStart < 0 || dstStart < 0) {
            return false;
        }
        if (srcStart + length > src.length || dstStart + length > dst.length) {
            return false;
        }

        int[] temp = new int[length];
        // Loop Invariant: temp[0, i) = src[srcStart, srcStart + i)
        for (int i = 0; i < length; i++) {
            temp[i] = src[srcStart + i];
        }

        // Loop Invariant: dst[dstStart, dstStart + i) = temp[0, i)
        for (int i = 0; i < length; i++) {
            dst[dstStart + i] = temp[i];
        }
        return true;
    }

    /**
     * Returns false if srcI + height < src.length or if dstI + height < dst.length. Additionally,
     * return false if srcJ + width < src[srcI through srcI + height].length or if
     * dstJ + width < dst[dstJ through dstJ + height].length. Additionally, return false if any
     * of the parameters srcI, srcJ, dstI, or dstJ are negative. Otherwise, return true.
     * This method copies the values from src[srcI][srcJ] through src[srcI + height][srcJ + width]
     * to the values in dst[dstI][dstJ] through dst[dstI + height][dstJ + width]
     */
    static boolean copy2DRange(int[][] src, int srcI, int srcJ, int[][] dst, int dstI, int dstJ,
            int height, int width) {
        //  you must document the invariants of any loop(s) with a comment.!!!!!!!!!!!!!!
        if (srcI < 0 || srcJ < 0 || dstI < 0 || dstJ < 0) {
            return false;
        }

        if (srcI + height > src.length || dstI + height > dst.length) {
            return false;
        }

        // Loop Invariant: For all rows k in [0, i), srcJ + width <= src[srcI + k].length and
        // dstJ + width <= dst[dstI + k].length
        for (int i = 0; i < height; i++) {
            if (srcJ + width > src[srcI + i].length || dstJ + width > dst[dstI + i].length) {
                return false;
            }
        }

        // Loop Invariant: For all rows k in [0, i), the values in
        // src[srcI + k][srcJ, srcJ + width) is equals to the values in
        // dst[dstI + k][dstJ, dstJ + width)
        for (int i = 0; i < height; i++) {
            if (!copyRange(src[srcI + i], srcJ, dst[dstI + i], dstJ, width)) {
                return false;
            }
        }
        return true;
    }
}
