import java.util.ArrayList;
// import java.util.Arrays;
import java.util.List;

/**
 * Represents a directory in the file system tree.
 * A directory can contain other directories and files as children.
 */
public class FolderNode extends FileSystemNode {

    private List<FileSystemNode> children;

    public FolderNode(String name, FolderNode parent) {
        super(name, parent);
        this.children = new ArrayList<>();
    }


    @Override
    public boolean isFolder() {
        return true;
    }

    /**
     * Returns a list view of the children contained directly inside this directory.
     * Modifying the returned list is not required to be supported.
     */
    public List<FileSystemNode> getChildren() {
        // return the list of child nodes (possibly a defensive copy)
        // looked up usage of List.copyOf for "defensive copies" to preserve original
        return List.copyOf(children);
    }

    /**
     * Searches the children of this directory for a node whose name matches the input.
     * Only direct children are considered, not deeper descendants.
     */
    public FileSystemNode getChildByName(String childName) {
        // scan children for a matching name and return the node if found
        for (FileSystemNode child : children) {
            if (child.getName().equals(childName)) {
                return child;
            }
        }
        System.out.println("child DNE");
        return null;
    }

    /**
     * Creates a new file directly inside this directory with the given name and size.
     * If a child with the same name already exists, no file is created and false is returned.
     * Otherwise the new file is added and true is returned.
     */
    public boolean addFile(String fileName, int size) {
        // implement uniqueness check and insertion of a new FileNode
        if (getChildByName(fileName) != null) {
            return false;
        }
        FileNode newFile = new FileNode(this, fileName, size);
        children.add(newFile);
        return true;
    }

    /**
     * Creates a new subdirectory directly inside this directory with the given name.
     * If a child with the same name already exists, no folder is created and false is returned.
     * Otherwise the new folder is added and true is returned.
     */
    public boolean addFolder(String folderName) {
        // implement uniqueness check and insertion of a new FolderNode
        if (getChildByName(folderName) != null) {
            return false;
        }
        FolderNode newFolder = new FolderNode(folderName, this);
        children.add(newFolder);
        return true;
    }

    /**
     * Searches this directory and all of its descendants for nodes whose name matches the input.
     * When a match is found, its full path can be printed by the caller using toString().
     */
    public boolean containsNameRecursive(String searchName) {
        // check this directory and all descendants for the given name
        // go through all children
        // if a child is a folder, call func on that folder, too

        boolean foundIt = false;
        for (FileSystemNode child : children) {
            if (child.getName().equals(searchName)) {
                System.out.println(child);
                foundIt = true;
            }
            // apparently, can't simply use child.isFolder to check if folder
            // computer thinks child is only FileSystemNode (not specific enough), so disallows containsNameRecursive
            if (child.isFolder()) {
                FolderNode childAsFolder = (FolderNode) child;
                boolean foundInFolder = childAsFolder.containsNameRecursive(searchName);
                foundIt = foundIt || foundInFolder;
            }
        }
        return foundIt;
    }

    @Override
    public int getHeight() {
        // compute the maximum height among children; empty folders have value 0
        if (children.size() == 0) {
            return 0;
        }
        int maxChildHeight = 0;
        for (FileSystemNode child : children) {
            maxChildHeight = Math.max(maxChildHeight, child.getHeight());
        }
        return 1 + maxChildHeight;
    }

    @Override
    public int getSize() {
        // sum the sizes of all files contained in this directory and its descendants
        int totalSize = 0;
        for (FileSystemNode child : children) {
            totalSize += child.getSize();
        }
        return totalSize;
    }

    @Override
    public int getTotalNodeCount() {
        // count this directory plus all descendant files and folders
        int nodeCount = 1;
        for (FileSystemNode child : children) {
            nodeCount += child.getTotalNodeCount();
            // nodeCount += child.isFolder() ? 1 : 0;
        }
        return nodeCount;
    }
}
