// print find even if different folders
// walking into a file
// name similarity
// file size number

import java.util.Scanner;

/**
 * Handles interactive navigation of the file system
 * This class reads commands from standard input, interprets them,
 * and invokes operations on the current directory node.
 */
public class Navigator {

    private final FileSystemTree fileSystem;
    private FolderNode currentDirectory;
    private boolean shouldExit;

    /**
     * Constructs a navigator for a given file system tree.
     * The starting location is the root directory.
     */
    public Navigator(FileSystemTree fst) {
        this.fileSystem = fst;
        this.currentDirectory = fst.getRoot();
    }

    /**
     * Starts a command loop that repeatedly reads a line of input,
     * interprets it as a command with arguments, and executes it until
     * a request to terminate is received.
     */
    public void run() {
        shouldExit = false;
        Scanner kb = new Scanner(System.in);
        System.out.print(currentDirectory.getName() + " % ");

        while (!shouldExit && kb.hasNextLine()) {
            // Prompt can be customized to show current path if desired.
            String line = kb.nextLine();
            processUserInputString(line);
            System.out.print(currentDirectory.getName() + " % ");
        }

        kb.close();
    }

    /**
     * Changes the current directory based on a single path argument.
     * Behavior should mirror typical Unix shells:
     *   - "."  refers to the current directory (no change).
     *   - ".." moves to the parent directory (if one exists).
     *   - Paths starting with "/" are interpreted from the root directory.
     *   - Other paths are interpreted relative to the current directory.
     */
    private void cd(String[] args) {
        // implement directory navigation
        if (args.length == 0) {
            System.out.println("No directory specified.");
            return;
        }
        if (args[0].equals(".")) {
            return;
        }
        if (args[0].equals("..")) {
            if (currentDirectory.getParent() != null) {
                currentDirectory = currentDirectory.getParent();
                return;
            }
            System.out.println("Parent of current directory does not exist.");
            return;
        }
        
        // then have to add stuff with the "/" paths and the other ones
        // adapted code taken from given processUserInputString
        
        FolderNode newCurrentDir;
        String[] parts = args[0].trim().split("/");
        // for (int i = 0; i < parts.length; i++) {
        //     System.out.println(i + ": " + parts[i]);
        // }
        int partsInitial;
        if (args[0].charAt(0) == '/') {
            newCurrentDir = fileSystem.getRoot();
            partsInitial = 1;
        } else {
            newCurrentDir = currentDirectory;
            partsInitial = 0;
        }
        // System.out.println("partsInitial: " + partsInitial);
        for (int i = partsInitial; i < parts.length; i++) {
            // System.out.println(i);
            FileSystemNode nextDir = newCurrentDir.getChildByName(parts[i]);
            if (nextDir == null) {
                System.out.println("Specified directory does not exist.");
                return;
            }
            if (!nextDir.isFolder()) {
                System.out.println("Specified directory path goes through files.");
                return;
            }
            // System.out.println("changed from (" + newCurrentDir + ") to (" + nextDir + ")");
            newCurrentDir = (FolderNode) nextDir;
        }
        currentDirectory = newCurrentDir;
    }

    /**
     * Lists all items contained directly in the current directory.
     * Output formatting can mirror typical file system listings.
     */
    private void ls(String[] args) {
        // print names of all child nodes of currentDirectory
        for (FileSystemNode child : currentDirectory.getChildren()) {
            System.out.println(child.getName());
        }
    }

    /**
     * Creates a new directory inside the current directory using the provided name.
     */
    private void mkdir(String[] args) {
        // read folder name from args and delegate to currentDirectory.addFolder(...)
        if (args.length == 0) {
            System.out.println("No folder name specified.");
            return;
        }
        if (currentDirectory.getChildByName(args[0]) != null) {
            System.out.println("File with name already exists.");
            return;
        }
        String newFolderName = args[0];
        currentDirectory.addFolder(newFolderName);
    }

    /**
     * Creates a new file inside the current directory with a given name and size.
     */
    private void touch(String[] args) {
        if (args.length < 2) {
            System.out.println("Must give both a name and size.");
            return;
        }
        String newInt = args[1];
        for (int i = 0; i < newInt.length(); i++) {
            if (!Character.isDigit(newInt.charAt(i))) {
                System.out.println("Specified size is not an integer.");
                return;
            }
        }
        if (currentDirectory.getChildByName(args[0]) != null) {
            System.out.println("File with name already exists.");
            return;
        }
        String newFileName = args[0];
        int newFileSize = Integer.parseInt(args[1]);
        currentDirectory.addFile(newFileName, newFileSize);
    }

    /**
     * Searches the current directory and its descendants for nodes with a given name
     * and prints their paths.
     */
    private void find(String[] args) {
        // use recursive search starting at currentDirectory
        if (args.length == 0) {
            System.out.println("Nothing specified to be found.");
            return;
        }
        String targetName = args[0];
        if (!currentDirectory.containsNameRecursive(targetName)) {
            System.out.println("File DNE.");
        }
    }

    /**
     * Prints the absolute path of the current directory, from the root to this node.
     */
    private void pwd(String[] args) {
        // use currentDirectory.toString() or similar path builder
        System.out.println(currentDirectory);
    }

    /**
     * Displays the contents of the current directory as a tree, optionally
     * respecting flags or depth limits if provided by the arguments.
     */
    private void tree(String[] args) {
        // implement tree-style printing with indentation and branch characters
        printIndentedChildren(currentDirectory, false);
    }

    private void printIndentedChildren(FileSystemNode node, boolean printSelf) {
        if (printSelf) {
            int relDepth = node.getDepth() - currentDirectory.getDepth() - 1;
            for (int i = 0; i < relDepth; i++) {
                System.out.print("\t");
            }
            System.out.println(node.getName());
        }
        if (!node.isFolder()) {
            return;
        }
        FolderNode folder = (FolderNode) node;
        for (FileSystemNode child : folder.getChildren()) {
            printIndentedChildren(child, true);
        }
    }

    /**
     * Prints how many nodes (files and folders) exist in the current directory
     * and all of its subdirectories.
     */
    private void count(String[] args) {
        // call a counting method on currentDirectory
        System.out.println(currentDirectory.getTotalNodeCount() - 1);
    }

    /**
     * Prints the total size of all files reachable from the current directory.
     */
    private void size(String[] args) {
        // call a size-calculation method on currentDirectory
        System.out.println(currentDirectory.getSize());
    }

    /**
     * Prints the depth of the current directory, defined as the number of edges
     * from the root directory down to this directory.
     */
    private void depth(String[] args) {
        // use a depth method on currentDirectory
        System.out.println(currentDirectory.getDepth());
    }

    /**
     * Prints the height of the current directory, defined as the longest downward
     * distance from this directory to any file or subdirectory beneath it.
     * An empty directory has value 0.
     */
    private void height(String[] args) {
        // use a height method on currentDirectory
        System.out.println(currentDirectory.getHeight());
    }

    /**
     * Signals that the interactive loop should terminate after the current command.
     */
    private void quit(String[] args) {
        shouldExit = true;
    }

    /**
     * Interprets a line of user input by splitting it into a command and arguments,
     * then forwarding control to the appropriate helper method.
     *
     * Example inputs and how they are interpreted:
     *   "ls"
     *       -> command: "ls"
     *          args: []
     *
     *   "mkdir docs"
     *       -> command: "mkdir"
     *          args: ["docs"]
     *
     *   "touch notes.txt 100"
     *       -> command: "touch"
     *          args: ["notes.txt", "100"]
     *
     *   "cd .."
     *       -> command: "cd"
     *          args: [".."]
     */
    public void processUserInputString(String line) {
        if (line == null || line.trim().isEmpty()) {
            return;
        }

        // System.out.println("Processing: " + line);
        String[] parts = line.trim().split("\\s+");
        String command = parts[0];
        String[] args = new String[parts.length - 1];
        System.arraycopy(parts, 1, args, 0, args.length);

        switch (command) {
            case "cd":
                cd(args);
                break;
            case "ls":
                ls(args);
                break;
            case "mkdir":
                mkdir(args);
                break;
            case "touch":
                touch(args);
                // System.out.println("touching now: args len " + args.length + " " + args[0]);
                break;
            case "find":
                find(args);
                break;
            case "pwd":
                pwd(args);
                break;
            case "tree":
                tree(args);
                break;
            case "count":
                count(args);
                break;
            case "size":
                size(args);
                break;
            case "depth":
                depth(args);
                break;
            case "height":
                height(args);
                break;
            case "quit":
                quit(args);
                break;
            default:
                // Unknown commands can be reported back to the user.
                System.out.println("Unrecognized command: " + command);
        }
    }
}
