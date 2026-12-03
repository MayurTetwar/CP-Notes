package Graph;

public class Allinone {
    
}
// route from 1 to n
// what is the minimum price of such a route?
// how many minimum-price routes are there? (modulo 10^9+7)
// what is the minimum number of flights in a minimum-price route?
// what is the maximum number of flights in a minimum-price route?
/*

public void solve(MyScanner sc){
        int n=sc.nextInt();
        int m=sc.nextInt();

        List<List<int[]>> list=new ArrayList<>();
        long[] cost=new long[n+1];

        for(int i=0;i<=n;i++){
            list.add(new ArrayList<>());
            cost[i]=longmax;
        }
        for(int i=0;i<m;i++){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int c=sc.nextInt();
            list.get(a).add(new int[]{b,c});
        }
        long mod=(long)1e9+7;
        int[] indegree=new int[n+1];

        PriorityQueue<long[]> pq=new PriorityQueue<>((a,b)->Long.compare(a[1], b[1]));

        pq.add(new long[]{1,0});
        cost[1]=0;

        while(!pq.isEmpty()){
            long[] curr=pq.poll();
            int idx=(int)curr[0];
            if(curr[1]>cost[idx])continue;
            for(int[] next:list.get(idx)){
                if(cost[next[0]]>curr[1]+next[1]){
                    cost[next[0]]=curr[1]+next[1];
                    pq.add(new long[]{next[0],cost[next[0]]});
                }
            }
        }

        for(int i=1;i<=n;i++){
            if(cost[i]==longmax) continue;
            for(int[] next:list.get(i)){
                if(cost[next[0]]==cost[i]+next[1]){
                    indegree[next[0]]++;
                }
            }
        }

        Queue<Integer> q=new LinkedList<>();
        long[] route=new long[n+1];
        int[] maxdis=new int[n+1];
        int[] mindis=new int[n+1];
        Arrays.fill(mindis,intmax);
        route[1]=1;
        mindis[1]=0;
        q.add(1);
        while(!q.isEmpty()){
            int curr=q.poll();
            if(curr==n){
                break;
            }
            for(int[] next:list.get(curr)){
                if(cost[next[0]]==cost[curr]+next[1]){
                    indegree[next[0]]--;
                    route[next[0]]=(route[next[0]]+route[curr])%mod;
                    maxdis[next[0]]=Math.max(maxdis[next[0]],maxdis[curr]+1);
                    mindis[next[0]]=Math.min(mindis[next[0]],mindis[curr]+1);
                    if(indegree[next[0]]==0){
                        q.add(next[0]);
                    }
                }
            }
        }
        out.print(cost[n]);
        out.print(" ");
        out.print(route[n]);
        out.print(" ");
        out.print(mindis[n]);
        out.print(" ");
        out.print(maxdis[n]);
    }
   
*/