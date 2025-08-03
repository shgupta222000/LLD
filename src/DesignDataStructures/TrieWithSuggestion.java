package DesignDataStructures;

/*
Design a Trie with Auto-Suggestion:
Support:

insert(word)

getWordsStartingWith(prefix) → return all words that start with given prefix.
----------------------------------------------------------
1) Clarify Requirements
Same as basic Trie but we need to retrieve all words for a prefix.

No ranking required? → For now, just return all matching words in any order.

Assume only lowercase a–z.

Max words? Depends on usage but generally thousands to millions — need it efficient.

2) Core Idea
Use standard Trie.

For insert, same as before.

For suggestion, first traverse to the node matching prefix, then DFS all paths below to collect complete words.
 */

import java.util.ArrayList;
import java.util.List;

class TrieNode1{
    TrieNode1[] children;
    boolean isEnd;
    public TrieNode1(){
        children = new TrieNode1[26];
        isEnd =false;
    }
}
public class TrieWithSuggestion {
    private TrieNode1 root;
    public TrieWithSuggestion(){
        root = new TrieNode1();
    }
    //Insert a word into trie;

    public void insert(String word){
        TrieNode1 node = root;
        for( char c: word.toCharArray()){
            int idx = c-'a';
            if(node.children[idx]==null){
                node.children[idx]= new TrieNode1();
            }
            node = node.children[idx];
        }
        node.isEnd=true;
    }
    //get all word that starting with given prefix.
    public List<String> getWordsStartingWith(String prefix){
        List<String>result = new ArrayList<>();
        TrieNode1 node =  root;
        //reach the noce of the prefix
        for( char c: prefix.toCharArray()){
            int idx = c-'a';
            if(node.children[idx] ==null){
                return result;
            }
            node = node.children[idx];
        }
        //from this node, Do dfs to collect words
        dfs(node,prefix,result);
        return result;
    }

    private void dfs( TrieNode1 node, String path,List<String> result){
        if(node.isEnd){
            result.add(path);
        }
        for( char c='a';c<='z';c++){
            int  idx =c-'a';
            if(node.children[idx]!=null){
                dfs(node.children[idx],path+c,result );
            }
        }
    }
}
/*
 How to Explain in Interview
🗣️ “This is an extension of a basic Trie.
insert is the same.
For suggestion, first find the node for the prefix.
Then I do a DFS to explore all possible paths down and collect complete words.
Each time I reach a node with isEnd = true, I add the built path to result.”

⏱️ Time Complexity:

insert: O(L)

getWordsStartingWith: O(P + k)

P = prefix length

k = total letters in all matches

📦 Space:

Trie stores all words.

Result list size depends on matches.

---------------
Common follow-up:

How to rank suggestions? → Use frequency counts at nodes or maintain a min-heap for top K.
 */