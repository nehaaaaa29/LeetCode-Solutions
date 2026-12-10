class Solution {
    public double myPow(double x, int n) {
        if(n==0)return 1.0;
        if(x==0)return 0.0;
        if(x==1)return 1.0;
        if(x==-1 && n%2 ==0)return 1.0;
        if(x==-1 && n%2!=0)return -1.0;
     long binForm=n;
     if(binForm<0){
      
        binForm=-binForm;
     }   
     double ans=1.0;
     while(binForm>0){
        if((binForm & 1L)==1L){
            ans*=x;
        }
        x*=x;
        binForm>>=1;

     }
     return (n < 0) ? (1.0 / ans) : ans;
    }
}