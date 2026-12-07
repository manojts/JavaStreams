import java.util.*;
public class Solution{
    public static void main(String args[]){

        List<Integer> numbers = List.of(10, 15, 20, 25, 30);

        //Print all numbers
        System.out.print("Print all numbers : ");
        numbers.stream().forEach(n -> System.out.print(n+", "));
        System.out.println();
        //Filter even numbers
        System.out.print("Filter even numbers : ");
        numbers.stream().filter(n -> n % 2 == 0).forEach(num -> System.out.print(num+", "));
        System.out.println();
        //Filter odd numbers
        System.out.print("Filter odd numbers : ");
        numbers.stream().filter(n -> n % 2 != 0).forEach(num -> System.out.print(num+", "));
        System.out.println();
        //Filter odd numbers
        System.out.print("Number greater than 20 : ");
        numbers.stream().filter(n -> n >= 20).forEach(num -> System.out.print(num+", "));
        System.out.println();

    }
}