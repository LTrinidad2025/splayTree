package org.example;

class Node {
    public String key;
    public String value;
    public Node left, right;
}

public class SplayTree {
    Node root;

    StringComparator text = new StringComparator();

    Node newNode(String key, String value){
        Node node = new Node();
        node.key = key;
        node.value = value;
        node.left = node.right = null;
        return node;
    }

    Node insert(String key, String value) {
        Node root1 = this.root;
        if(root == null){
            return newNode(key, value);
        }

        root1 = splay(root1, key, value);

        if(text.compare(root.key, key) == 0){return root1;}
        Node node = newNode(key, value);
        if(text.compare(root.key, key) == 1){
            node.right = root;
            node.left = root.left;
            root.left = null;
        }else{
            node.left = root;
            node.right = root.right;
            root.right = null;
        }
        return node;
    }

    Node splay(Node root, String key, String value) {
        if (text.compare(root.key, key) == 1){
            if (root.left == null)
                return root;
            if (text.compare(root.left.key, key) == 1) {
                root.left.left = splay(root.left.left, key, value);
                root = rightRot(root);
            }
            else if (text.compare(root.left.key, key) == -1) {
                root.left.right = splay(root.left.right, key, value);
                if (root.left.right != null){
                    root.left = leftRot(root.left);
                }
            }
            return (root.left == null) ? root : rightRot(root);
        }else if (text.compare(root.key, key) == -1){
            if (root.right == null)
                return root;
            if (text.compare(root.left.key, key) == 1) {
                root.right.left = splay(root.right.left, key, value);
                if (root.right.left != null){
                    root.right = rightRot(root.right);
                }
            }
            else if (text.compare(root.left.key, key) == -1) {
                root.right.right = splay(root.right.right, key, value);
                root = leftRot(root);
            }
            return (root.right == null) ? root : leftRot(root);
        }
        return root;
    }

    void delete(String key) {
        this.root = deleteRec(this.root, key);
    }

    Node deleteRec(Node root, String key) {
        if (root == null){return root;}
    
        switch (text.compare(root.key, key)) {
            case 1:
                root.left = deleteRec(root.left, key);
                break;
            case -1:
                root.right = deleteRec(root.right, key);
                break;
            default:
                if (root.left == null)
                    return root.right;
                else if (root.right == null)
                    return root.left;
                root.key = minValue(root.right);
                root.right = deleteRec(root.right, root.key);
                break;
        }
    
        return root;
    }

    String minValue(Node root) {
        String minv = root.key;
        while (root.left != null) {
            minv = root.left.key;
            root = root.left;
        }
        return minv;
    }

    String search(String key) {
        return searchRec(this.root, key);
    }

    String searchRec(Node root, String key) {
        if (root == null){return key + " is not a key of this tree.";}
        if (text.compare(root.key, key) == 0){return ("Value of " + key + ": " + root.value);}
        if (text.compare(root.key, key) == -1){return searchRec(root.right, key);}
        return searchRec(root.left, key);
    }

    Node leftRot(Node n){ Node m = n.right; n.right = m.left; m.left = n; return m;}

    Node rightRot(Node n){Node m = n.left;n.left = m.right;m.right = n;return m;}
}
