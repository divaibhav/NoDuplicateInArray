public class Main {
    public static void main(String[] args) {
        MyDataStructure myDataStructure = new MyDataStructure(2);

        boolean result = myDataStructure.insert(15);
        System.out.println("result = " + result);
        myDataStructure.print();
        result = myDataStructure.insert(20);
        myDataStructure.insert(25);
        myDataStructure.insert(50);
        myDataStructure.insert(65);
        myDataStructure.print();
        result = myDataStructure.insert(65);
        System.out.println("result = " + result);
        myDataStructure.print();
        myDataStructure.insert(105);
        myDataStructure.insert(225);
        myDataStructure.insert(125);
        myDataStructure.insert(625);
        myDataStructure.insert(986);
        myDataStructure.insert(1125);
        myDataStructure.insert(9825);
        myDataStructure.print();


    }
}
