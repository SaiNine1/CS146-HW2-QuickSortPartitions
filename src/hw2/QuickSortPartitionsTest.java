package hw2;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;

public class QuickSortPartitionsTest {
    @Test
    public void testLomutoSortedArray() {
        int[] arr = {10,17,19,21,44,55,57,63,65,67};
        int pivotIndex = QuickSortPartitions.lomutoPartition(arr, 0, arr.length - 1);
        assertEquals(9, pivotIndex);

    }

    @Test
    public void testLomutoEmptyArray() {
        int[] arr = {};
        int pivotIndex = QuickSortPartitions.lomutoPartition(arr, 0, arr.length - 1);
        assertEquals(-1, pivotIndex);
    }

    @Test
    public void testLomutoUnsortedArray() {
        int[] arr = {84,3,7,1,9,6,2,5};
        int pivotIndex = QuickSortPartitions.lomutoPartition(arr, 0, arr.length - 1);
        assertEquals(3, pivotIndex);
    }

    @Test
    public void testHoareSortedArray() {
        int[] arr = {10,17,19,21,44,55,57,63,65,67};
        int pivotIndex = QuickSortPartitions.hoarePartition(arr, 0, arr.length - 1);
        assertEquals(0, pivotIndex);
    }

    @Test
    public void testHoareEmptyArray() {
        int[] arr = {};
        int pivotIndex = QuickSortPartitions.hoarePartition(arr, 0, -1);
        assertEquals(-1, pivotIndex);
    }

    @Test
    public void testHoareUnsortedArray() {
        int[] arr = {84,3,7,1,9,6,2,5};
        int pivotIndex = QuickSortPartitions.hoarePartition(arr, 0, arr.length - 1);
        assertEquals(6, pivotIndex);
    }
}
