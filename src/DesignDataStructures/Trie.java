package DesignDataStructures;
/*
Implement a Trie
🚩 Question
Design and implement a Trie (Prefix Tree).
Supports:

insert(word)

search(word)

startsWith(prefix)
---------------------------------------
1) Clarify Requirements
It’s case-sensitive? → Usually lowercase a–z.

Only alphabets? → Yes.

Unlimited words.

Needs to efficiently support prefix lookups.
2) 2) Core Idea
Trie Node:

Each node has an array/map of children nodes (one for each character).

Each node may have a flag: isEnd → indicates end of word.

Trie:

Root node is empty.

Insert: Traverse or create nodes for each character.

Search: Traverse by each char, check isEnd.

startsWith: Traverse, don’t care about isEnd.

👉 Space: O(N*K) for N words of avg length K.
 */

class TrieNode{
    TrieNode[] children;
    boolean isEnd;
    public TrieNode(){
        children = new TrieNode[26];
        isEnd = false;
    }
}
public class Trie {
    private TrieNode root;

    public Trie(){
        root =new TrieNode();
    }

    //Insert a new word in Trie
    public void insert(String word){
        TrieNode node = root;
        for(char c: word.toCharArray()){
            int idx = c-'a';

            if(node.children[idx]==null){
                node.children[idx]=new TrieNode();
            }
            node= node.children[idx];
        }
        node.isEnd=true;
    }
    public boolean search(String word){
        TrieNode node =root;
        for(char c:word.toCharArray()){
            int idx= c-'a';
            if(node.children[idx]==null){
                return false;
            }
            node = node.children[idx];
        }
        return node.isEnd;
    }

    public boolean startsWith(String prefix){
        TrieNode node =root;

        for( char c: prefix.toCharArray()){
            int idx = c-'a';
            if(node.children[idx]==null){
                return false;
            }
            node =node.children[idx];
        }
        return true;
    }
}
/*
✅ 4) How to Explain in Interview
🗣️ “Each TrieNode has an array of 26 children — one for each lowercase letter.
isEnd marks the end of a word.
insert walks each character, creating nodes as needed.
search walks the path and checks isEnd.
startsWith just walks the path but doesn’t care about isEnd — so it works for prefix match.”

⏱️ Time Complexity:

insert: O(L) where L = word length.

search: O(L)

startsWith: O(P) where P = prefix length.

📦 Space Complexity:

Depends on total unique prefixes. In worst case, every char is unique → O(N * L).

Edge Cases
Empty string? Often valid.

Prefix same as word? Yes, both can exist.
 */