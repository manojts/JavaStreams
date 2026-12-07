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

        //Map
        //Convert String to uppercase
        List<String> names = List.of("manoj", "rahul", "kiran");
        System.out.print("Convert to Uppercase : ");
        names.stream().map(n->n.toUpperCase()).forEach(name -> System.out.print(name+", "));
        System.out.println();

        //Sqaure each number in the list
        System.out.print("Square Each number ");
        numbers.stream().map(n->n * n).forEach(n -> System.out.print(n+", "));
        System.out.println();

        //Length of each string 
        System.out.print("Length Each string ");
        names.stream().map(n->n.length()).forEach(n -> System.out.print(n+", "));
        System.out.println();

        //Number to String
        System.out.print("Number to string ");
        numbers.stream().map(n->String.valueOf(n)).forEach(n -> System.out.print(n+", "));
        System.out.println();

    }
}