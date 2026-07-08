import java.util.ArrayList;

public class String {
    public static void main(String []args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("loga");
        list.add("maha");
        list.add("jana");
        list.add("nabesh");
        System.out.println("list of names:" + list);
        System.out.println("size of list:" + list.size());
        System.out.println("name at index 3:" + list.get(3));
        list.set(2, "suresh");
        System.out.println("updated list:" + list);
    
    }
}
