import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Variable et types
        int age = 25;
        float size = 181.0f;
        String name = "Dani";
        long longRan = 23;
        short shortRan = 2;
        boolean boolRan = true;
        double doubleRan = 23.02;
        char charRan = 'a';
        final var varTypeRan = 181.0f;
        extracted(age, size, longRan, shortRan, boolRan, doubleRan, charRan, varTypeRan);
        System.out.printf("%d", age);
        System.out.print(age + size + longRan);
        //Les operations
        float agePlusSize = age + size ;
        double sizeMinusDoubleRan = size - doubleRan;
        System.out.println();
        System.out.println(agePlusSize + ',' + sizeMinusDoubleRan);
        //les tableaux
        int[][] matrix = new int[3][5];
        soutAllMatrix(matrix);
        //branchement conditionnel
        if(matrix.length>5){
            System.out.println("Matrix is too large");
            }
        else{
            System.out.println("Matrix is small enough");
        }
        //La boucle while
        long currentTime = System.currentTimeMillis();
        long biggestLongPossible = 9223372036854775807L;
        //List<Long> biggestLongPossibleList = new ArrayList<>();
        //biggestLongPossibleList = createLongList(biggestLongPossibleList);
        //Collections.sort(biggestLongPossibleList);
        //Collections.binarySearch(biggestLongPossibleList,biggestLongPossible);
        for(int i = 0; i<age; i++){
            System.out.println(i);
        }
        Person person = new Person(age, size, name);
        person.print();
    }


    //function extracted
    private static void extracted(int age, float size, long longRan, short shortRan, boolean boolRan, double doubleRan, char charRan, float varTypeRan) {
        System.out.println(age + "," + size + "," + longRan + "," + shortRan + "," + boolRan + "," + doubleRan + "," + charRan + "," + varTypeRan);
    }

    //les tableaux
    private static void soutAllMatrix (int[]... varargs){
        for(int var[]: varargs){
            System.out.println(var);
        }
    }

    private static List<Long> createLongList(List<Long> longList){
        for (long i = 0; i < 9223372036854775807L; i++){
            longList.add(i);
        }
        return longList;
    }

}