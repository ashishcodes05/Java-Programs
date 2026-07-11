public class TriesB {
    static class Node {
        Node children[] = new Node[26];
        boolean eow;
        int freq;
        public Node(){
            for(int i = 0; i < children.length; i++){
                children[i] = null;
            }
            eow = false;
            freq = 1;
        }
    }

    public static Node root = new Node();

    public static void insert(String word){
        Node curr = root;

        for(int level = 0; level < word.length(); level++){
            int idx = word.charAt(level) - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            } else {
                curr.children[idx].freq++;
            }
            curr = curr.children[idx];
        }

        curr.eow = true;
    }

    public static boolean search(String key){
        Node curr = root;

        for(int level = 0; level < key.length(); level++){
            int idx = key.charAt(level) - 'a';
            if(curr.children[idx] == null){
                return false;
            }

            curr = curr.children[idx];
        }

        return curr.eow == true;
    }

    //Word Break Problem
    public static boolean wordBreak(String key){ //Google
        if(key.length() == 0){
            return true;
        }

        for(int i = 1; i <= key.length(); i++){
            if(search(key.substring(0,i)) && wordBreak(key.substring(i))){
                return true;
            }
        }

        return false;
    }

    public static void findPrefix(Node root, String ans){
        if(root == null){
            return;
        }

        if(root.freq == 1){
            System.out.println(ans);
            return;
        }

        for(int i = 0; i < root.children.length; i++){
            if(root.children[i] != null){
                findPrefix(root.children[i], ans + (char)(i + 'a'));
            }
        }
    }

    //StartWith problem
    public static boolean startWith(String prefix){
        Node curr = root;

        for(int level = 0; level < prefix.length(); level++){
            int idx = prefix.charAt(level) - 'a';
            if(curr.children[idx] == null){
                return false;
            }

            curr = curr.children[idx];
            
        }

        return true;
    }

    //Unique Substring Problem
    private static int countNodes(Node root){
        if(root == null){
            return 0;
        }
        int count = 0;
        for(int i = 0; i < 26; i++){
            if(root.children[i] != null){
                count += countNodes(root.children[i]);
            }
        }

        return count + 1;
    }

    public static int uniqueSubstring(String word){
        if(word == ""){
            return 0;
        }

        for(int i = 0; i < word.length(); i++){
            String Suffix = word.substring(i);
            insert(Suffix);
        }

        return countNodes(root);
    }

    public static void main(String[] args) {
        String words[] = {"zebra", "dog", "duck", "dove"};
        for(int i = 0; i < words.length; i++){
            insert(words[i]);
        }
        findPrefix(root, "");
    }
}
