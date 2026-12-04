public class RecursionTester {
    public static void main(String[] args) {

        System.out.println("PRINT IN REVERSE");
        // String[] values = {"a", "b", "c", "d"};
        // SinglyLinkedList<String> testList = new SinglyLinkedList<String>(values);
        ListNode third = new ListNode("c");
        ListNode second = new ListNode("b", third);
		ListNode first = new ListNode("a", second);
        Recursion.printListInReverse(first);
        System.out.println();
        first.setNext(null);
        Recursion.printListInReverse(first);
        System.out.println();
        Recursion.printListInReverse(null);
        System.out.println("\n");

        System.out.println("INFECT");
        String[][] testGrid = {
            {"vaccinated", "vulnerable", "vulnerable"},
            {"infected", "vulnerable", "vaccinated"},
            {"infected", "vaccinated", "vulnerable"}
        };
        Recursion.infect(testGrid, 1, 1);
        Recursion.infect(testGrid, 100, 100);
        Recursion.infect(testGrid, -1, -1);
        for (int r = 0; r < testGrid.length; r++) {
            System.out.print("[");
            for (int c = 0; c < testGrid[0].length; c++) {
                System.out.print(testGrid[r][c]);
                if (c != testGrid[0].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
        System.out.println();
        testGrid = new String[][] {
            {"vaccinated"}
        };
        Recursion.infect(testGrid, 0, 0);
        System.out.println(testGrid[0][0]);
        testGrid = new String[][] {
            {"infected", "vulnerable"}
        };
        System.out.println(testGrid[0][0] + " " + testGrid[0][1]);
        Recursion.infect(testGrid, 0, 1);
        System.out.println(testGrid[0][0] + " " + testGrid[0][1]);
        testGrid = null;
        try {
            Recursion.infect(testGrid, 0, 0);
        } catch(Exception e) {
            System.out.println(e);
        }
        testGrid = new String[][] {
            {"vulnerable", "vaccinated"},
            {"vulnerable"},
            {"infected"},
            {"vulnerable", "vulnerable"}
        };
        Recursion.infect(testGrid, 0, 1);
        Recursion.infect(testGrid, 1, 1);
        Recursion.infect(testGrid, 1, 0);
        for (int i = 0; i < testGrid.length; i++) {
            for (int j = 0; j < testGrid[i].length; j++) {
                System.out.print(testGrid[i][j]);
            }
            System.out.println();
        }
        System.out.println();
        
        System.out.println("JUMP UP STAIRS");
        for (int i = 1; i <= 4; i++) {
            System.out.println(Recursion.countWaysToJumpUpStairs(i));
        }
        System.out.println();

        System.out.println("NONCONSEC SUBSETS");
        for (int i = 1; i < 8; i++) {
            System.out.println(i + ": " + Recursion.countNonConsecutiveSubsets(i));
        }
        System.out.println();

        System.out.println("MERGE");
        int[] unsorted = {1, 5, 3, 7, 9, 8, 6, 2, 0, 4};
        Recursion.mergeSort(unsorted);
        System.out.print("[");
        for (int c = 0; c < unsorted.length; c++) {
            System.out.print(unsorted[c]);
            if (c != unsorted.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        unsorted = new int[] {1};
        Recursion.mergeSort(unsorted);
        System.out.print("[");
        for (int c = 0; c < unsorted.length; c++) {
            System.out.print(unsorted[c]);
            if (c != unsorted.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        unsorted = new int[] {};
        Recursion.mergeSort(unsorted);
        System.out.println(unsorted);
        unsorted = null;
        try {
            Recursion.mergeSort(unsorted);
        } catch(Exception e) {
            System.out.println(unsorted);
        }
        System.out.println();

        // subsets
        System.out.println("SUBSETS");
        Recursion.printSubsets("abcd");
        Recursion.printSubsets("a");
        try {
            Recursion.printSubsets(null);
        } catch(Exception e) {
            System.out.println(e);
        }
        System.out.println();

        // permutations
        System.out.println("PERMUTATIONS");
        Recursion.printPermutations("abcde");
        Recursion.printPermutations("a");
        Recursion.printPermutations("");
        try {
            Recursion.printPermutations(null);
        } catch(Exception e) {
            System.out.println(e);
        }
        System.out.println();

        // quicksort
        System.out.println("QUICKSORT");
        unsorted = new int[] {9, 8, 7, 6, 5, 4, 3, 2, 1};
        Recursion.quickSort(unsorted);
        for (int i : unsorted) {
            System.out.print(i + ", ");
        }
        System.out.println();
        unsorted = new int[] {1};
        Recursion.quickSort(unsorted);
        for (int i : unsorted) {
            System.out.print(i + ", ");
        }
        System.out.println();
        unsorted = new int[] {};
        Recursion.quickSort(unsorted);
        System.out.println(unsorted);
        unsorted = null;
        try {
            Recursion.quickSort(unsorted);
        } catch(Exception e) {
            System.out.println(unsorted);
        }
        System.out.println();

        // hanoi: confirmed what was printed by checking manually with erasers of different sizes on desk
        System.out.println("HANOI");
        Recursion.solveHanoi(0);
        Recursion.solveHanoi(1);
        System.out.println();
        Recursion.solveHanoi(2);
        System.out.println();
        Recursion.solveHanoi(3);
        System.out.println();
        Recursion.solveHanoi(4);
        System.out.println("\n");

        // scav hunt
        System.out.println("SCAV HUNT");
        int[] times = {3, 7, 9};
        int[] points = {10, 15, 10};
        System.out.println(Recursion.scavHunt(times, points));
        times = new int[] {1, 2, 3};
        points = new int[] {5, 10, 15};
        System.out.println(Recursion.scavHunt(times, points));
        times = new int[] {1};
        points = new int[] {5};
        System.out.println(Recursion.scavHunt(times, points));
        times = null;
        points = null;
        try {
            System.out.println(Recursion.scavHunt(times, points));
        } catch(Exception e) {
            System.out.println(e);
        }
        times = new int[] {4, 9};
        points = new int[] {5, 1};
        System.out.println(Recursion.scavHunt(times, points));
        times = new int[] {4, 8};
        points = new int[] {5, 1};
        System.out.println(Recursion.scavHunt(times, points));
        // times = new int[] {4, 8};
        // points = new int[] {5, 1};
        // System.out.println(Recursion.scavHunt(times, points));
    }
}
