import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

public class ArrayShuffle {
    Random rand = new Random();
    int[] intArray = new int[10];
    String[] stringArray = new String[10];


    public void testArrayInt() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Starting Integer array.");

        String prompt = "";
        do {
            System.out.print("Choose your  operation: add(a),delete(d), shuffle(m),sort(s), print(p), quit(q): ");
            prompt = scanner.nextLine();
            switch (prompt) {
                case "a" -> addIntArray();
                case "d" -> delIntArray();
                case "m" -> shuffleIntArray(intArray);
                case "s" -> sortIntArray(intArray);
                case "p" -> printIntArray(intArray);
                case "q" -> {
                    break;
                }
            }
        }
        while (!prompt.equals("q"));
    }

    public void delIntArray() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Array: " + Arrays.toString(intArray));
        System.out.println("Cnoose item to delete: ");
        int target = scanner.nextInt();
        int index = -1;
        boolean isRemoved = false;
        if ((index = indexOf(intArray, target)) != -1) {
            intArray[index] = 0;
            isRemoved = true;
        }
        if (!isRemoved) {
            System.out.println("Item not found.");
        } else {
            System.out.println("Array: " + Arrays.toString(intArray));
        }
    }

    public void delStringArray() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Array: " + Arrays.toString(stringArray));
        System.out.println("Cnoose item to delete: ");
        String target = scanner.nextLine();
        int index = -1;
        boolean isRemoved = false;
        if ((index = indexOf(stringArray, target)) != -1) {
            stringArray[index] = null;
            isRemoved = true;
        }
        if (!isRemoved) {
            System.out.println("Item not found.");
        } else {
            System.out.println("Array: " + Arrays.toString(stringArray));
        }
    }

    public void testArrayStrings() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Create an array of Strings such as countries or fruits...");
        System.out.println("Starting String array.");

        String prompt = "";
        do {
            System.out.print("Choose your  operation: add(a),delete(d), shuffle(m),sort(s), print(p), quit(q): ");
            prompt = scanner.nextLine();
            switch (prompt) {
                case "a" -> addStringArray();
                case "d" -> delStringArray();
                case "m" -> shuffleStringArray(stringArray);
                case "s" -> sortStringArray(stringArray);
                case "p" -> printStringArray(stringArray);
                case "q" -> {
                    break;
                }
            }
        }
        while (!prompt.equals("q"));
    }

    public void printIntArray(int[] list) {
        System.out.println("Array: " + Arrays.toString(list));
    }

    public void printStringArray(String[] list) {
        System.out.println("Array: " + Arrays.toString(list));
    }

    public void addIntArray() {
        int val = rand.nextInt(100) + 1;
        if ((indexOf(intArray, val)) != -1) {
            System.out.println("Duplicate item " + val + " not added.");
            return;
        }
        boolean outOfSpace = true;
        for (int i = 0; i < intArray.length; i++) {
            // Can only add if value at i is 0
            if (intArray[i] == 0) {
                intArray[i] = val;
                // outOfSpace because something was added
                outOfSpace = false;
                break;
            }
        }
        if (outOfSpace) {
            System.out.println("No more space");
        } else {
            System.out.println("Integer Array: " + Arrays.toString(intArray));
        }
    }

    public void sortIntArray(int[] array) {
        Arrays.sort(array);
        System.out.println("Array: " + Arrays.toString(array));
    }

    public void sortStringArray(String[] array) {
        //  Use Arrays sort with a custom comparator that moves nulls to end
        // This uses a lambda expression for brevity
        Arrays.sort(array, (a, b) -> {
                    if (a == null) return 1;       // Move null values to the end
                    if (b == null) return -1;
                    return a.compareTo(b);
                });

        /* Following uses an anonymous class to accomplish the same thing as above:
          Arrays.sort(array, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                if (a == null)
                    return 1; // Move null values to the end.
                if (b == null)
                    return -1;
                return a.compareTo(b);
                }
        })
         */
        System.out.println("String Array: " + Arrays.toString(array));
    }

    // Find the index of target or return -1
    public int indexOf(int[] numbers, int target) {

        int index = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                index = i;
                break;
            }
        }
        return index;
    }

    // Find the index of target or return -1
    public int indexOf(String[] strArray, String target) {
        int index = -1;
        for (int i = 0; i < strArray.length; i++) {
            if (strArray[i] != null && strArray[i].equals(target)) {
                index = i;
                break;
            }
        }
        return index;
    }

    public void addStringArray() {
       Scanner scanner = new Scanner(System.in);
        System.out.println("Add new item: ");
        String target = scanner.nextLine();

        if ((indexOf(stringArray, target)) != -1) {
            System.out.println("Duplicate item not added.");
            return;
        }

        boolean outOfSpace = true;
        for (int i = 0; i < stringArray.length; i++) {
            if (stringArray[i] == null) {
                stringArray[i] = target;
                outOfSpace = false;
                break;
            }
        }
        if (outOfSpace) {
            System.out.println("No more space");
        } else {
            System.out.println("StringArray: " + Arrays.toString(stringArray));
        }
    }

    public void shuffleIntArray(int[] array) {
        // Shuffle the array using Fisher-Yates algorithm
        Random rand = new Random();
        for (int i = array.length - 1;
             i > 0; i--) {
            int j = rand.nextInt(i + 1);
            // Swap numbers[i] with numbers[j]
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
        // Print the shuffled array
        System.out.println("Shuffled array: " + Arrays.toString(array));
    }

    public void shuffleStringArray(String[] array) {
        // Shuffle the array using Fisher-Yates algorithm

        for (int i = array.length - 1;
             i > 0; i--) {
            int j = rand.nextInt(i + 1);
            // Swap numbers[i] with numbers[j]
            String temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
        // Print the shuffled array
        System.out.println("Shuffled array: " + Arrays.toString(array));
    }

}
