class AmstrongNumber {
    public boolean isArmstrong(int n) {
        int n_backup=n, sum=0;
        int r=0;
        while(n>0){
            r=n%10;
            sum=sum+(r*r*r);
            n=n/10;
        }
        if(sum==n_backup)   return true;
        else return false;
    }
}