import java.util.Arrays;

public class MyDataStructure {
    int[] array;
    int nextAvailableIndex;
    public MyDataStructure(int initialSize){
        array = new int[initialSize];
        nextAvailableIndex = 0;
    }

    public boolean insert(int element){
        boolean response = false;
        boolean flag = false;
        for(int i = 0; i < nextAvailableIndex; i++){
            if(array[i] == element){
                flag = true;
                break;
            }
        }
        if(!flag){
           if(nextAvailableIndex == array.length){
               // create new array and copy the elements of the existing array into it
               newArray();
           }
                array[nextAvailableIndex] = element;
                response = true;
                nextAvailableIndex++;

        }

        return response;
    }

    public void print(){
        System.out.print("[");
        for (int i = 0; i < nextAvailableIndex; i++) {
            System.out.print(array[i]);
            if(i < nextAvailableIndex - 1){
                System.out.print(", ");
            }

        }
        System.out.println("]");
    }

    public  void newArray(){
        System.out.println("New array created");
        int[] brr = new int[array.length * 2];
        for (int i = 0; i < nextAvailableIndex; i++) {
            brr[i] = array[i];
        }
        array = brr;
    }


}
