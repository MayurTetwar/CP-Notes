package Graph;

import java.util.*;

/*
Kosaraju's algorithm is used to find all Strongly Connected Components (SCCs) in a directed 
graph in (O(V+E)) time.
SSC means, the component in which the each vertex can be reach to another vertex.
*/

public class Kosaraju {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();

        List<List<Integer>> list=new ArrayList<>();
        List<List<Integer>> rev=new ArrayList<>();

        for(int i=0;i<=n;i++){
            list.add(new ArrayList<>());
            rev.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++){
            int a=sc.nextInt();
            int b=sc.nextInt();

            list.get(a).add(b);
            rev.get(b).add(a);
        }

        boolean[] visi1=new boolean[n+1];
        boolean[] visi2=new boolean[n+1];

        Stack<Integer> stk=new Stack<>();

        // STEP 1: Find finishing order
        for(int i=1;i<=n;i++){
            if(!visi1[i]){
                dfs(list,visi1,stk,i);
            }
        }

        int[] ans=new int[n+1];
        int no=1;

        // STEP 2: Traverse reversed graph
        while(!stk.isEmpty()){
            int curr=stk.pop();

            if(!visi2[curr]){
                dfs2(rev,visi2,ans,curr,no);
                no++;
            }
        }

        System.out.println(no-1);

        for(int i=1;i<=n;i++){
            System.out.print(ans[i]+" ");
        }
    }

    public static void dfs(List<List<Integer>> list,
                    boolean[] visi,
                    Stack<Integer> stk,int curr){

        visi[curr]=true;

        for(int next:list.get(curr)){
            if(!visi[next]){
                dfs(list,visi,stk,next);
            }
        }

        // Store node only after completing DFS
        stk.push(curr);
    }

    public static void dfs2(List<List<Integer>> list,
                    boolean[] visi,int[] ans,
                    int curr,int no){

        visi[curr]=true;
        ans[curr]=no;

        for(int next:list.get(curr)){
            if(!visi[next]){
                dfs2(list,visi,ans,next,no);
            }
        }
    }
}
