// Segment Tree Implementation

class Segment_Tree{
    int n ;
    int [] t;
    public void segment_tree(int n){
       this.n = n;
       t = new int [4*n];
    }
    public void build(int [] a, int ver , int tl , int tr){
        if(tl==tr){
           t[ver]=a[tl];
        }
        else{
            int mid = tl + (tr-tl)/2;
            build(a,2*ver,tl,mid);
            build(a,2*ver+1,mid+1,tr);
            t[ver] = t[ver*2]+t[ver*2+1];
        }
    }
    public int sum(int v, int tl, int tr, int l, int r) {
    	if (l > r) return 0;
    	if (l == tl && r == tr) {
        	return t[v];
    	}
    	int tm = (tl + tr) / 2;
    	return sum(v*2, tl, tm, l, min(r, tm))+sum(v*2+1, tm+1, tr, max(l, tm+1), r);
    }

    public void update(int v, int tl, int tr, int pos, int new_val) {
    	if (tl == tr) {
        	t[v] = new_val;
    	} 
    	else {
        	int tm = (tl + tr) / 2;
        	if (pos <= tm) update(v*2, tl, tm, pos, new_val);
        	else update(v*2+1, tm+1, tr, pos, new_val);
       		t[v] = t[v*2] + t[v*2+1];
    	}
    }
}
