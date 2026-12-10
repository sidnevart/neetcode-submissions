class TrieNode {
    TrieNode [] childs;
    boolean isEndFlag;

    public TrieNode(){
        this.isEndFlag = false;
        this.childs = new TrieNode[26];
    }

    public boolean containsChild(char key){
        if (childs[key - 'a'] == null){
            return false;
        }
        return true;
    }

    public void createNode(TrieNode newNode, char c){
        childs[c - 'a'] = newNode;
    }

    public void setEnd(){
        isEndFlag = true;
    }

    public TrieNode getNode(char c){
        return childs[c - 'a'];
    }

    public boolean isEnd(){
        return isEndFlag;
    }
}


class PrefixTree {
    TrieNode root;
    public PrefixTree() {
        this.root = new TrieNode();
    }

    public void insert(String word) {   
        // "word" -> [w, o, r, d];
        // wood -> [w, o, o, d]
        TrieNode node = root;
        for (char c : word.toCharArray()){
            if (node.containsChild(c)){
                node = node.getNode(c);
            } else {
                TrieNode child = new TrieNode();
                node.createNode(child, c);
                node = node.getNode(c);
            }
        }
        node.setEnd();
    }

    public boolean search(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()){
            if (!node.containsChild(c)){
                return false;
            }
            node = node.getNode(c);
        }

        return node.isEnd();
    }

    public boolean startsWith(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()){
            if (!node.containsChild(c)){
                return false;
            }

            node = node.getNode(c);
        }

        return true;
    }
}
