public class MyBSTTester {
    public static void main(String[] args) {
        // create tree with 1-7
        // MyBST<Integer> tree = new MyBST();
        // tree.add(4);
        // tree.add(2);
        // tree.add(1);
        // tree.add(3);
        // tree.add(6);
        // tree.add(5);
        // tree.add(7);

        // // checking contains
        // for (int i = 1; i < 8; i++) {
        //     System.out.println("Check contains " + i + " (yes): " + tree.contains(i));
        // }
        // System.out.println("Check contains -1 (no): " + tree.contains(-1));
        // System.out.println("Check contains 8 (no): " + tree.contains(8));

        // // checking add and toString
        // System.out.println(tree);

        // // check getNodeWithValue
        // System.out.println(tree.getNodeWithValue(6, tree.getRoot()));
        // System.out.println(tree.getNodeWithValue(2, tree.getRoot()));
        // System.out.println(tree.getNodeWithValue(4, tree.getRoot()));
        // System.out.println(tree.getNodeWithValue(-1, tree.getRoot()));

        // // remove: DNE
        // System.out.println(tree.remove(-1));
        
        // // remove: leaf
        // System.out.println(tree.remove(5));
        // System.out.println(tree);
        // tree.add(5);
        // System.out.println(tree);

        // // remove: has left and right
        // System.out.println(tree.remove(6));
        // System.out.println(tree);
        // tree.remove(4);
        // System.out.println(tree);

        // // after remove check contains: 1, 2, 3, 5, 7
        // for (int i : new int[] {1, 2, 3, 5, 7}) {
        //     System.out.println("Check contains (yes) " + i + ": " + tree.contains(i));
        // }
        // System.out.println("Check contains -1 (no): " + tree.contains(-1));
        // System.out.println("Check contains 8 (no): " + tree.contains(8));
        // System.out.println("Check contains 4 (no): " + tree.contains(4));
        // System.out.println("Check contains 6 (no): " + tree.contains(6));

        // System.out.println("\nAUTOTESTER TESTS\n");
        // System.out.println("String of names");
        // MyBST<String> nameTree = new MyBST<String>();
        // String[] strings = { "Judy", "Alice", "Lucas", "Henry", "Shriya", "Joshua", "Alex",
		// 	"Remi", "James", "Jojo", "Grayden", "Morgan", "Matthew", "Nick",
		// 	"Jayden", "Sam", "Rose", "Autrin", "Ava", "Daniel", "Owen", "Connor", "Runshi",
		// 	"Boyan", "Garret", "Kai", "Ryder", "Max", "Olivia"};
        // for (String name : strings) {
        //     nameTree.add(name);
        //     System.out.println(nameTree);
        // }
        // for (String name : strings) {
        //     System.out.println("Height: " + name + " " + nameTree.getNodeWithValue(name, nameTree.getRoot()).getHeight());
        // }
        // nameTree.remove(strings[strings.length - 1]); // Olivia
        // System.out.println("After removing Olivia:");
        // for (String name : new String[] {"Owen", "Nick", "Morgan", "Remi"}) {
        //     System.out.println("Height: " + name + " " + nameTree.getNodeWithValue(name, nameTree.getRoot()).getHeight());
        // }
        // System.out.println(nameTree);
        // nameTree.remove(strings[4]); // Shriya
        // System.out.println("After removing Shriya:");
        // for (String name : new String[] {"Rose", "Remi", "Sam", "Lucas", "Judy"}) {
        //     System.out.println("Height: " + name + " " + nameTree.getNodeWithValue(name, nameTree.getRoot()).getHeight());
        // }
        // System.out.println("Sam's left should be Remi, is: " + nameTree.getNodeWithValue("Sam", nameTree.getRoot()).getLeft());
        // System.out.println("Lucas's right should be Sam, is: " + nameTree.getNodeWithValue("Lucas", nameTree.getRoot()).getRight());
        // System.out.println(nameTree);
        // nameTree.remove(strings[0]); // Judy
        // System.out.println("After removing Judy:");
        // for (String name : new String[] {"Lucas", "Sam", "Kai"}) {
        //     System.out.println("Height: " + name + " " + nameTree.getNodeWithValue(name, nameTree.getRoot()).getHeight());
        // }
        // System.out.println(nameTree);

        MyBST<String> test20 = new MyBST<String>();
        test20.add("a");
        test20.add("b");
        test20.add("c");
        System.out.println(test20);
        test20.remove("a");
        System.out.println(test20);

        MyBST<String> test22 = new MyBST<String>();
        test22.add("a");
        test22.add("c");
        test22.add("b");
        test22.add("bb");
        System.out.println(test22);
        test22.remove("a");
        System.out.println(test22);
    }
}
