/**
 * Provides utility methods for processing Object arrays.
 */
package Week4;

public class ArrayProcessor {

    /**
     * Determines the length of an Object array by iterating through its elements
     * until an ArrayIndexOutOfBoundsException is triggered.
     *
     * @param a the array whose length is to be determined
     * @return the number of elements in the array
     */
    public int getArrayLength(Object[] a) {
        int count = 0;

        try {
            // Deliberately loop past the end of the array to trigger an exception
            while (true) {
                Object t = a[count];
                count++;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            // Exception serves as the loop terminator once the array bounds are exceeded
        }

        return count;
    }
}