import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class StringLengthComparator implements Comparator<String> {
    @Override
    public int compare(String s1, String s2) {
        return Integer.compare(s1.length(), s2.length());
    }
}

class IntegerComparator implements Comparator<Integer> {
    @Override
    public int compare(Integer o1, Integer o2) {
        return o2 - o1;
    }
}

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "bananaaa", "cherry");
        list.sort(null);
        System.out.println(list);
        list.sort(new StringLengthComparator());
        System.out.println(list);

        List<Integer> intList = Arrays.asList(5, 2, 9, 1);
        intList.sort(null);
        System.out.println(intList);
        intList.sort(new IntegerComparator());
        System.out.println(intList);


        ArrayList<Student> students = new ArrayList<>();
        Student s1 = new Student(20, "Alice");
        Student s2 = new Student(22, "Bob");
        students.add(s1);
        students.add(s2);
        students.sort((student1, student2) -> student2.age - student1.age);
        for(Student s : students) {
            System.out.println(s.name + " - " + s.age);
        }
    }
}