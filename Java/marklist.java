import java.util.ArrayList;

public class marklist {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(85);
        marks.add(90);
        marks.add(78);
        marks.add(92);
        System.out.println("List of marks:" + marks);
        
        int largest = marks.get(0);
        for (int i =1;i<marks.size();i++){
            if(marks.get(i)>largest){
                largest=marks.get(i);
            }
        }
        System.out.println("Largest mark:" + largest);
        System.out.println("Remove one mark:" + marks.remove(1));
    }
}
