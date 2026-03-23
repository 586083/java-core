package datastructure.core.arrays;

public class SingleDimensionArray {

    /***
     * Access: O(1)
     * Search: O(n)
     * Insertion: O(n)
     * Deletion: O(n)
     * @return
     */

    public static int[] getIntArray() {
        int[] intArray = new int[5];
        intArray[0] = 10;
        intArray[1] = 30;
        intArray[2] = 20;
        intArray[3] = 40;
        intArray[4] = 50;
        return intArray;
    }


    public static String[] getStringArray() {
        String[] stringArray = new String[5];
        stringArray[0] = "Raj";
        stringArray[1] = "Kumar";
        stringArray[2] = "Francis";
        stringArray[3] = "She";
        stringArray[4] = "He";
        return stringArray;
    }

    public static char[] getCharArray() {
        char[] charArray = new char[5];
        charArray[0] = 'R';
        charArray[1] = 'K';
        charArray[2] = 'F';
        charArray[3] = 'S';
        charArray[4] = 'H';
        return charArray;
    }

    //[0,1]-2, 0 , 0 --> [1], 1 --> [0]
    public static int[] deleteIntArray(int[] intArray , int index) {
        if(index < 0 || index >= intArray.length)
            return intArray;
        for (int i = index; i < intArray.length -1; i++) {
            intArray[i] = intArray [i+1];
        }
        intArray[intArray.length -1] = 0;
        return intArray;
    }
}
