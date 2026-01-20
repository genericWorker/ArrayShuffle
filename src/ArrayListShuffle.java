import java.util.*;

public class ArrayListShuffle {
    List<Integer> intAL = new ArrayList<>();
    List<String> stringAL = new ArrayList<>();
    Random rand = new Random();
    String category;
  // zilch, nought, zip, null, nothing, zero, nada, blank, empty,

    public static void main(String[] args) {
        ArrayListShuffle shuffle = new ArrayListShuffle();
        shuffle.allTestDriver();
        ArrayShuffle arrayShuffle = new ArrayShuffle();
        arrayShuffle.testArrayStrings();
        arrayShuffle.testArrayInt();
    }

    public void allTestDriver() {
        testArrayListStrings();
        testArrayListInt();
        ArrayShuffle arrShuffle = new ArrayShuffle();
        arrShuffle.testArrayStrings();
        arrShuffle.testArrayInt();
    }



    public void testArrayListStrings() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Create an ArrayList of Strings such as countries or fruits...");
        System.out.println("Enter category, e.g. fruits, colors, etc: ");
        category = scanner.nextLine();
        String prompt = "";
        do {
            System.out.print("Choose your operation: add (a),delete(d), shuffle(m),sort(s), print(p), quit(q): ");
            prompt = scanner.nextLine();
            switch (prompt) {
                case "a" -> addStringAL();
                case "d" -> delStringAL();
                case "m" -> shuffle(stringAL);
                case "s" -> sort(stringAL);
                case "p" -> print(stringAL);
                case "q" -> {
                    break;
                }
            }
        }
        while (!prompt.equals("q"));
    }

    public void print(List list) {
        System.out.println("ArrayList: " + list);
    }

    public void delStringAL() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(stringAL);
        System.out.println("Cnoose item to delete: ");
        String item = scanner.nextLine();
        boolean isRemoved = stringAL.remove(item);
        if (!isRemoved) {
            System.out.println("Item not found.");
        } else {
            System.out.println("ArrayList: " + stringAL);
        }
    }

    public void delIntAL() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(intAL);
        System.out.println("Choose item to delete: ");
        Integer val = scanner.nextInt();
        boolean isRemoved = intAL.remove(val);
        if (!isRemoved) {
            System.out.println("Item + " + val + " not found.");
        } else {
            System.out.println("ArrayList: " + intAL);
        }
    }


    public void addIntAL() {
        int val = rand.nextInt(100) + 1;
        if (intAL.contains(val)) {
            System.out.println("Duplicate item " + val + " not added.");
            return;
        }
        intAL.add(val);
        System.out.println("Integers: " + intAL);
    }


    private String toUpperFirstChar(String str) {
       return str.substring(0, 1).toUpperCase() + str.substring(1);
    }


    public void addStringAL() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter new item: ");
        String item = scanner.nextLine();
        if (stringAL.contains(item)) {
            System.out.println("Duplicate item not added.");
            return;
        }
        stringAL.add(item);
        System.out.println(toUpperFirstChar(category) + ": " + stringAL);

    }


    public void shuffle(List list) {
        Collections.shuffle(list);
        System.out.println("ArrayList: " + list);
    }

    public void sort(List list) {
        Collections.sort(list);
        System.out.println("ArrayList: " + list);
    }

    public void testArrayListInt() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Starting Integer ArrayList.");

        String prompt = "";
        do {
            System.out.print("Choose your  operation: add(a),delete(d), shuffle(m),sort(s), print(p), quit(q): ");
            prompt = scanner.nextLine();
            switch (prompt) {
                case "a" -> addIntAL();
                case "d" -> delIntAL();
                case "m" -> shuffle(intAL);
                case "s" -> sort(intAL);
                case "p" -> print(intAL);
                case "q" -> {
                    break;
                }
            }
        }
        while (!prompt.equals("q"));
    }






}
