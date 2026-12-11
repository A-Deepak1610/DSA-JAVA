class LockingTree {
    int[] parent;
    Map<Integer,Integer> lock;
    List<Integer>[] adj;
    public LockingTree(int[] parent) {
        this.parent=parent;
        lock=new HashMap<>();
        int n=parent.length;
        adj=new ArrayList[n];
        for(int i=0;i<n;i++)adj[i]=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(parent[i]!=-1)
            adj[parent[i]].add(i);
        }
    }
    public boolean lock(int num, int user) {
        if(lock.containsKey(num))return false;
        lock.put(num,user);
        return true;
    }
    
    public boolean unlock(int num, int user) {
        if(!lock.containsKey(num)||lock.get(num)!=user)return false;
        lock.remove(num);
        return true;
    }
    
    public boolean upgrade(int num, int user) {
        if(lock.containsKey(num))return false;
        if(!anscestorCheck(num)) return false;
        if(!descendantCheck(num))return false;
        removeDescendantLock(num);
        lock.put(num,user);
        return true;
    }
    private boolean anscestorCheck(int num){
        while(parent[num]!=-1){
            num=parent[num];
            if(lock.containsKey(num))return false;
        }
        return true;
    }
    private boolean descendantCheck(int num){
        for(int nei:adj[num]){
            if(lock.containsKey(nei))return true;
            if(descendantCheck(nei))return true;
        }
        return false;
    }
    private void removeDescendantLock(int num){
        for(int nei:adj[num]){
            if(lock.containsKey(nei))lock.remove(nei);
            removeDescendantLock(nei);
        }
    }
}

/**
 * Your LockingTree object will be instantiated and called as such:
 * LockingTree obj = new LockingTree(parent);
 * boolean param_1 = obj.lock(num,user);
 * boolean param_2 = obj.unlock(num,user);
 * boolean param_3 = obj.upgrade(num,user);
 */