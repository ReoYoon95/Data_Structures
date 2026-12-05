package idusw.dsa.Reo261204_exam_ex;

public class IntegerArrayList implements IntegerListInterface {
    private Integer[] item;
    private int numItems;
    private static final int DEFAULT_CAPACITY = 64;
    private final int NOT_FOUND = -1;

    public IntegerArrayList() {  // 생성자 1
        item = new Integer[DEFAULT_CAPACITY];
        numItems = 0;
    }

    public IntegerArrayList(int n) {  // 생성자 2
        item = new Integer[n];
        numItems = 0;
    }

    @Override
    public void add(int i, Integer x) {

    }

    @Override
    public void append(Integer x) {
        if (numItems >= item.length) { /*에러 처리*/ }
        else {
            item[numItems] = x;
            numItems++;
        }

    }

    @Override
    public Integer remove(int i) {
        return 0;
    }

    @Override
    public boolean removeItem(Integer x) {
        return false;
    }

    @Override
    public Integer get(int i) {
        return 0;
    }

    @Override
    public void set(int i, Integer x) {

    }

    @Override
    public int indexOf(Integer x) {
        return 0;
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public void clear() {

    } //인터페이스로 부터 클래스 구현

}
