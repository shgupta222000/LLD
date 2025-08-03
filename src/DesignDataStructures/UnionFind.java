package DesignDataStructures;
/*
Design and implement a Disjoint Set (Union-Find)

find(int x) → find the root of the set containing x

union(int x, int y) → merge the sets containing x and y

Optionally: support path compression and union by rank for efficiency
---------------------------------------------------------------------------------
Clarify Requirements
Input: n elements, labeled 0 to n-1.

Initially, each element is in its own set.

Need to efficiently check if two elements are connected or merge their sets.

Should support path compression and union by rank/size → standard optimization.

------------------------------------------------------------------------------------
Core Idea
Parent Array: each element points to its parent → if parent[i] = i, then i is the root.

Path Compression: during find, make all nodes on the path point directly to the root.

Union by Rank: attach the smaller tree under the larger one to keep trees shallow.
 */
public class UnionFind {
    private int[] parent;
    private int[] rank;
    public UnionFind(int size){
        parent = new int[size];
        rank = new int[size];
        //Initially each node is its own parent.
        for(int i=0;i<size;i++){
            parent[i]=i;
            rank[i]=i;
        }
    }
    public int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);//path compression
        }
        return parent[x];
    }

    public void union(int x, int y){
        int rootx =find(x);
        int rooty = find(y);

        if(rootx==rooty){
            return;
        }
        if(rank[rootx]<rank[rooty]){
            parent[rootx]=rooty;
        } else if (rank[rootx]>rank[rootx]) {
            parent[rooty]=rootx;
        }else{
            parent[rooty]=rootx;
            rank[rootx]++;
        }

    }
    //check if two node are connected(int x, int y)

    public boolean connnected( int x, int y){
        return find(x)==find(y);
    }
}
/*
How to Explain in Interview
🗣️ “I use an array parent[] where each node points to its parent.
The find method compresses paths by making every node on the path point directly to the root — this flattens the tree over time.
union uses rank to always attach the smaller tree under the larger — this keeps trees shallow and operations fast.
Combined, these give near constant-time performance for huge sets.”

⏱️ Time Complexity:

Each operation: O(α(N)), where α(N) is the inverse Ackermann function → practically constant for all realistic N.

📦 Space:

O(N) for parent and rank arrays.
Edge Cases
Union of already connected sets → safe, does nothing.

Find of out-of-bounds? → Should validate input in production code.

Multiple unions still maintain near-flat structure due to optimizations.

✅ Use Cases:

Kruskal’s MST

Connected components in undirected graphs

Dynamic connectivity problems
 */