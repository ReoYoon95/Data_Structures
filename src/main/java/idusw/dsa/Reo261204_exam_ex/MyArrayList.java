package idusw.dsa.Reo261204_exam_ex;

public class MyArrayList {
    private Integer[] item; // Integer : int 형을 효과적으로 다루기 위한 Wrapper Class
    private int numItems;
    private static final int DEFAULT_CAPACITY = 64;
    private static final int NOT_FOUND = -1;

    public MyArrayList() {  // 생성자 1
        item = new Integer[DEFAULT_CAPACITY];
        numItems = 0;
    }

    public MyArrayList(int n) {  // 생성자 2
        item = new Integer[n];
        numItems = 0;
    }

    public void add(int k , Integer x) {
        if (numItems >= item.length)
        { /*에러 처리*/ }    // 배열 용량 초과
        else {
            for (int i = numItems-1; i >= k; i--) // 최초 비교 : (numItems - 1) >= numItems 이므로 거짓
                item[i+1] = item[i];   // shift right
            item[k] = x;
            numItems++;
        }
    }
    public void append(Integer x) { // method signature (서명), 메소드에 대한 사용법 정의
        add(numItems, x);
    }
    public Integer remove(int k) {  // 리턴값 추가, public 접근 수정자
        if (isEmpty() || k < 0 || k > numItems-1)
            return null;
        else {
            Integer tmp = item[k];
            for (int i = k; i <= numItems-2; i++)
                item[i] = item[i+1];   // shift left
            numItems--;
            return tmp;
        }
    }
    public boolean removeItem(Integer x) {
        int k = 0;
        while (k < numItems && item[k] != x)
            k++;
        if (k == numItems) return false;
        else {
            for (int i = k; i <= numItems-2; i++)
                item[i] = item[i+1];   // shift left
            numItems--;
            return true;
        }
    }
    public Integer get(int i) {
        if (i >= 0 && i <= numItems-1)
            return item[i];
        else return null;
    }
    public void set(int i, Integer x) {
        if (i >= 0 && i <= numItems-1)
            item[i] = x;
        else { /* 에러 처리 */ }
    }
    public int indexOf(Integer x) {
        int i = 0;
        while (i < numItems && item[i] != x)
            i++;
        if (i == numItems) return NOT_FOUND;
        else return i;  // x = item[i]는 i번 원소
    }
    public int size() {
        return numItems;
    }
    public boolean isEmpty() {
        return numItems == 0;
    }
    public void clear() {
        item = new Integer[item.length];
        numItems = 0;
    }

    public String toString() { // Object 클래스의 toString()를 재정의함
        String str = "[";
        for(int i = 0; i < numItems; i++) { // 1 - 7 : 원소 7개, 인덱스 0 ~ 6, numItems 은 7
            str = str + item[i];
            if(i < numItems-1)  // numItems - 1 은 6
                str += ", "; // [원소1, 원소2, .... 원소n,]
        }
        return str + "]";
    }

    public int getMaxIdx() { // 리스트 원소들 중 값이 가장 큰 원소의 인덱스를 반환
        Integer max = item[0];
        int idx = 0;
        for (int i = 1; i < numItems; i++) {
            if (max < item[i]) {
                max = item[i]; // = : assignment operator, 배정 연산자
                idx = i;
            }
        }
        return idx;
    }
    public Integer getMaxValue() {
        return item[this.getMaxIdx()];
    }

    public int getMinIdx() {
        Integer min = item[0];
        int idx = 0;
        for (int i = 1; i < numItems; i++) {
            if (item[i] < min) {
                min = item[i];
                idx = i;
            }
        }
        return idx;
    }
    public Integer getMinValue() {
        return item[this.getMinIdx()];
    }

    public MyArrayList subList(int fromIndex, int toIndex) { // 반환값 : Integer[] 인 경우 원소값들만 반환
        // subList(from, to) : from ~ to 까지 원소들을 갖는 리스트 반환
        MyArrayList ret = new MyArrayList(); // ret : add, append ... , toString(), getMaxIdx() 등을 가짐
        for(int i = fromIndex; i <= toIndex; i++) {
            ret.append(item[i]);
        }
        return ret;
    }
    public MyArrayList cloneList() {
        return this.subList(0, numItems-1);
    }

}
