class Addition {
    void add(String a, String b){
        System.out.println("sum:"+(a+b));
    }
    void add(int d,int t,int c){
        System.out.println("sum:"+(d+t+c));
    }
    public static void main(String[] args){
        Addition a = new Addition();
        a.add("cc","dd");
    }
}