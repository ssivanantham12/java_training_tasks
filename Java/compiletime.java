class sbi{
    void withdraw(String bankname,int amount){
        System.out.println("bank name:"+bankname);
        System.out.println("withdraw amount:"+amount);
    }
    void balance(String branch,String accounttype,int balance){
        System.out.println("branch:"+branch);
        System.out.println("account type:"+accounttype);
        System.out.println("balance:"+balance);
    }
    public static void main(String[] args){
        sbi s = new sbi();
        s.withdraw("SBI",10000);
        s.balance("polachi","savings",5000);
    }
}
