class WordNode {
    WordNode [] childs = new WordNode[26];
    boolean isEndOfWord = false;

    public WordNode(){

    }

    public boolean containsLetter(char c){
        return childs[c - 'a'] != null;
    }

    public void createChild(WordNode child, char c){
        childs[c - 'a'] = child;
    }

    public WordNode getChildNode(char c){
        return childs[c - 'a'];
    }

    public void setEnd(){
        isEndOfWord = true;
    }

    public boolean isEnd(){
        return isEndOfWord;
    }
}

class WordDictionary {
    WordNode root;
    public WordDictionary() {
        root = new WordNode();
    }

    public void addWord(String word) {
        WordNode node = root;
        for (char letter : word.toCharArray()){
            if (!node.containsLetter(letter)){
                WordNode symbolNode = new WordNode();
                node.createChild(symbolNode, letter);
            }
            node = node.getChildNode(letter);
        }
        node.setEnd();
    }

    public boolean search(String word) {
        return traverse(word, root);
    }

    public boolean traverse(String word, WordNode start){
        WordNode node = start;
        for (int i = 0; i < word.length(); i++){
            char letter = word.charAt(i);
            if (letter == '.'){
                for (int cIdx = 0; cIdx < 26; cIdx++){
                    if (node.childs[cIdx] != null){
                        boolean res = traverse(word.substring(i + 1), node.childs[cIdx]);
                        if (res){
                            return true;
                        }
                    }
                }
                return false;
            } 

            if (!node.containsLetter(letter)){
                return false;
            }

            node = node.getChildNode(letter);
        }

        return node.isEnd();
    }
}
