
public class Tree {
    private TreeNode root;

    public Tree() {
        root = null;
    }

    private class TreeNode {

        public Patient data;
        public TreeNode left, right;

        public TreeNode(Patient patient) {
            data = patient;
            left = null;
            right = null;
        }
    }

    //Prints tree elements at root node
    private void printTree(TreeNode rootnode) {
        if (rootnode != null) {
            printTree(rootnode.left);
            System.out.println(rootnode.toString());
            printTree(rootnode.right);
        }
    }

    boolean alreadyExist = true;

    public boolean add(Patient patient) {
        root = addNode(root, new TreeNode(patient));
        return alreadyExist;
    }

    private TreeNode addNode(TreeNode root, TreeNode newNode) {
        if (root == null) {
            return newNode;
        } else {
            if (PatientIdentity.isLessThan(newNode.data.getPatientIdentity(), root.data.getPatientIdentity())) {
                root.left = addNode(root.left, newNode);
            } else {
                if (PatientIdentity.isLessThan(root.data.getPatientIdentity(), newNode.data.getPatientIdentity())) {
                    root.right = addNode(root.right, newNode);
                } else {
                    alreadyExist = false;
                }
            }

        }
        return root;
    }

    public Patient find(PatientIdentity id) {
        TreeNode foundPatient = findNode(root, id);
        if (foundPatient == null) {
            return null;
        } else return foundPatient.data;
    }

    private TreeNode findNode(TreeNode root, PatientIdentity id) {
        if (root == null) {
            return null;
        } else {
            if (PatientIdentity.match(root.data.getPatientIdentity(), id)) {
                return root;
            } else {
                if (PatientIdentity.isLessThan(root.data.getPatientIdentity(), id)) {
                    return findNode(root.right, id);
                } else {
                    return findNode(root.left, id);
                }
            }
        }
    }

    private Stack<TreeNode> treeStack = new Stack<TreeNode>(100);

    private void findTheLeftMostTreeNode(TreeNode node, Stack<TreeNode> stack) {
        while (node != null) {
            stack.push(node);
            node = node.left;
            //findTheLeftMostTreeNode( node.left, stack);
        }

    }

    //Iterator for tree using Stack
    public void initStack() {
        treeStack.empty();
        findTheLeftMostTreeNode(root, treeStack);
    }

    public TreeNode nextStack() {
        TreeNode returnNode = treeStack.pop();
        findTheLeftMostTreeNode(returnNode.right, treeStack);
        return returnNode;
    }
}
