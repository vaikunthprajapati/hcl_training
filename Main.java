import java.util.*;
import java.util.function.*;
// interface A {
//     void show();
// }

// public class Main {
//     public static void main(String[] args) {

//         A obj = () -> {
//             System.out.println("Hello Java");
//         };

//         obj.show();
//     }
// }


// interface A {
//     void show(int a);
// }

// public class Main {
//     public static void main(String[] args) {

//         A obj = (a) -> {
//             System.out.println(a);
//         };

//         obj.show(10);
//     }
// }

// interface A {
//     void add(int a, int b);
// }

// public class Main {
//     public static void main(String[] args) {

//         A obj = (a, b) -> {
//             System.out.println(a + b);
//         };

//         obj.add(10, 20);
//     }
// }

// interface A {
//     int square(int a);
// }

// public class Main {
//     public static void main(String[] args) {

//         A obj = (a) -> {
//             return a * a;
//         };

//         System.out.println(obj.square(5));
//     }
// }

// interface A {
//     int add(int a, int b);
// }

// public class Main {
//     public static void main(String[] args) {

//         A obj = (a, b) -> {
//             return a + b;
//         };

//         System.out.println(obj.add(10, 20));
//     }
// }

// interface A {
//     int calculate(int a, int b);
// }

// public class Main {
//     public static void main(String[] args) {

//         A obj = (a, b) -> {
//             System.out.println("Calculating...");
//             int sum = a + b;
//             System.out.println("Result: " + sum);
//             return sum;
//         };

//         System.out.println(obj.calculate(10, 20));
//     }
// }

// import java.util.*;

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Integer> list = new ArrayList<>();

//         list.add(10);
//         list.add(20);
//         list.add(30);
//         list.add(40);

//         list.forEach(n -> {
//             System.out.println(n);
//         });
//     }
// }



// interface A {
//     void show(String a, String b, int c,int d);
    
// }

// public class Main {

//     public static void main(String[] args) {
//         A obj = (a,b,c,d)-> {
//             System.out.println("Hello " + a.concat(b));
//             System.out.println("Your age is: " + (c+d));

//         };
//         obj.show("Vaikunth", " Prajapati", 10, 11);
//     }
// }

// import java.util.ArrayList;

// /**
//  * Main
//  */
// public class Main {

//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();
//         list.add(10);
//         list.add(20);
//         list.add(30);
//         list.add(40);
//         int final sum = 0;
//         list.forEach(n -> {System.out.println(n);
//             sum += n;
//             System.out.println(sum);
//         });
//     }
// }

// import java.util.function.Predicate;

// /**
//  * Main
//  */
// public class Main {

//     public static void main(String[] args) {
//         Predicate<Integer> isEven = n -> n%2 == 0;

//         System.out.println(isEven.test(10));
//         System.out.println(isEven.test(5));
//     }
// }

// import java.util.function.Predicate;

// /**
//  * Main
//  */
// public class Main {

//     public static void main(String[] args) {
//         Predicate<Double> isEligible = n -> n>= 60;
//         System.out.println(isEligible.test(75.0));
//         System.out.println(isEligible.test(45.0));
//     }
// }

// import java.util.function.Predicate;

// /**
//  * Main
//  */
// public class Main {

//     public static void main(String[] args) {
//         Predicate<Integer> greaterThanTen = n -> n>10;
//         Predicate<Integer> isEven = n -> n%2 == 0;

//         Predicate<Integer> result = greaterThanTen.and(isEven);
//         System.out.println(result.test(5));
//         System.out.println(result.test(10));

//     }
// }

// import java.util.Arrays;
// import java.util.List;
// import java.util.function.Predicate;

// /**
//  * Main
//  */
// public class Main {

//     public static void main(String[] args) {
//         List<Integer> numbers = Arrays.asList(10,15,20,25,30,35);

//         Predicate<Integer> isEven = n-> n%2 == 0;
//         numbers.stream().filter(isEven).forEach(System.out::println);
//     }
// }

// import java.util.function.Function;

// /**
//  * Main
//  */
// public class Main {

//     public static void main(String[] args) {
//         Function<Integer,Integer> multiply = n -> n*2;
//         Function<Integer,Integer> add = n -> n+10;
//         Function<Integer,Integer> result = multiply.andThen(add);

//         System.out.println(result.apply(5));


//     }
// }


/**
 * Main
 */

// class Student{
//     String name;
//     int age;

//     Student(String name, int age){
//         this.name = name;
//         this.age = age;
//     }
// }
// public class Main {

//     public static void main(String[] args) {
//         Consumer<Student> display = s-> {
//             System.out.println("Name: " + s.name); 
//             System.out.println("Age: " + s.age); 
//     };
//         Student obj = new Student("Vaikutnh", 21);

//         display.accept(obj);
//     }
// }


// import java.util.function.*;
// /**
//  * Main
//  */
// public class Main {

//     public static void main(String[] args) {
//         Supplier<Integer> randomNumber = ()-> new Random().nextInt(100);
//         System.out.println(randomNumber.get());
//     }
// }


// import java.time.*;
// /**
//  * Main
//  */
// public class Main {

//     public static void main(String[] args) {
//         Supplier<LocalDateTime> dateTime = () ->LocalDateTime.now();
//         System.out.println(dateTime.get());
//     }
// }


/**
 * Main
 */
// public class Main {

//     public static void main(String[] args) {
//         Function<String,Integer> convert = Integer::parseInt;

//         int a = convert.apply("100");
//         System.out.println(a+20);
//     }
// }


/**
 * Main
 */
// public class Main {

//     public static void main(String[] args) {
//         List<String> names = Arrays.asList("rahul", "priya", "Ganesh", "Nammo");
//         names.sort(String::compareToIgnoreCase);
//         System.out.println(names);
//     }
// }


// class Outer {

//     int x = 10;

//     class Inner {

//         void show() {
//             System.out.println(x);
//         }
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         Outer obj = new Outer();

//         Outer.Inner innerObj = obj.new Inner();

//         innerObj.show();
//     }
// }