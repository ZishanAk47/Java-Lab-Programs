public class Main {
    public static void main(String[] args) {
        int[] arr = {42, 17, 8, 99, 23};
        int key = 99;
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                 index = i;
                 break;
            }
        }
        if (index == -1) {
            System.out.println(key + " not found");
        } else {
            System.out.println(key + " found at index " + index);
        }
    }
} // END OF PROGRAM