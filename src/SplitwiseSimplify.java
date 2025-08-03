import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SplitwiseSimplify {
    //Tc=O(n!)
    public int minTransfer(int[][]tranasactions)
    {
        Map<Integer,Integer>memberVsBalanceMap=new HashMap<>();

        for(int[]txn: tranasactions)
        {
            int from=txn[0];
            int to=txn[1];
            int amount=txn[2];
            //incoming-outgoing
            memberVsBalanceMap.put(from,memberVsBalanceMap.getOrDefault(from,0)-amount);
            memberVsBalanceMap.put(to,memberVsBalanceMap.getOrDefault(to,0)-amount);


        }
        List<Integer>balances=new ArrayList<>();
        for(int amount :memberVsBalanceMap.values())
        {
            if(amount!=0)
            {
                balances.add(amount);
            }
        }
        return dfs(balances,0);
    }
    private int dfs(List<Integer>balancesList,int currentIndex)
    {
        if(balancesList.size()==0||currentIndex>=balancesList.size())return 0;
        if(balancesList.get(currentIndex)==0)return dfs(balancesList, currentIndex+1);
        int currentVal= balancesList.get(currentIndex);
        int minTxnCount=Integer.MAX_VALUE;
        for(int txnIndex=currentIndex+1;txnIndex<balancesList.size();txnIndex++)
        {
            int nextVal=balancesList.get(txnIndex);
            //onePositive one negative then txn can happens
            if(currentVal*nextVal<0)
            {
                balancesList.set(txnIndex,currentVal+nextVal);
                minTxnCount=Math.min(minTxnCount,1+dfs(balancesList,currentIndex+1));
                balancesList.set(txnIndex,nextVal);
                if(currentVal+nextVal==0)break;
            }
        }
        return 0;
    }
}
