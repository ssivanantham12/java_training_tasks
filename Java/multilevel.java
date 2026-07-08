class bank {
    void show() {
        System.out.println("bank name: SBI");
    }
}

class account_no extends bank {
    void display() {
        System.out.println("account no: 1234567890");
    }
}

class balance extends account_no {
    void print() {
        System.out.println("balance: 10000");
    }
}

public class multilevel {
    public static void main(String[] args) {
        balance b = new balance();
        b.show();
        b.display();
        b.print();
    }
}