//package idusw.dsa.Reo261204_exam_ex.list;
//
//import idusw.dsa200412345.IntegerArrayList;
//
//import java.util.ArrayList;
//
//public class ArrayListTest {
//    public static void main(String[] args) {
//        IntegerArrayList list = new IntegerArrayList(32);
//        list.append(1);
//        list.append(2);
//        list.append(3);
//
//        for(int i = 0; i < list.size(); i++)
//            System.out.println(list.get(i));
//
//        ArrayList<Integer> integerList = new ArrayList<>(); // ArrayList<E>
//        ArrayList<String> stringArrayList = new ArrayList<>();
//
//        for(int i = 0; i < 10; i++) {
//            stringArrayList.add("wish " + i);
//        }
//        for(int i = 0; i < stringArrayList.size(); i++) { // size() : list가 저장할 수 있는 원소 수 반환
//            System.out.printf("%s ", stringArrayList.get(i));
//        }
//        System.out.println();
//        stringArrayList.remove(4); // 원소가 삭제 : 오버헤드가 적음
//        stringArrayList.add(4, "haha");
//        for(int i = 0; i < stringArrayList.size(); i++) { // size() : list가 저장할 수 있는 원소 수 반환
//            System.out.printf("%s ", stringArrayList.get(i));
//        }
//    }
//}
