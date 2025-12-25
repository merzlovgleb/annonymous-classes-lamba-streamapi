import java.util.*;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        var person = new Person("dd");
        var runnableHolder = new RunnableHolder(() -> {
            System.out.println("Person is running");
        });

        runnableHolder.run();

        Runnable runnable = () -> {
            System.out.println("Person is running");
        };

        new RunnableHolder(runnable).run();

        Callable<String> callable = () -> {
            return "Person is running";
        };
        Callable<Integer> callableInteger = () -> 1;
        /*() -> {
            return 1;
        }*/

        Comparator<Integer> comparator = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1 - o2;
            }
        };

        int[] a = {1, 2, 3, 4, 5, 6, 7, 8};
        Person[] persons = {
                new Person("Misha"),
                new Person("Sasha"),
                new Person("Dasha"),
                new Person("Pasha"),
                new Person("Vasya"),
                new Person("Kolya"),
        };

   /*     Arrays.sort(persons, new Comparator<Person>() {
            @Override
            public int compare(Person o1, Person o2) {
                *//*if (o1.getName().length() > o2.getName().length()) {
                    return 1;
                } else if (o1.getName().length() == o2.getName().length()) {
                    return 0;
                } else {
                    return -1;
                }*//*

                return o1.getName().length() - o2.getName().length();
            }
            (o1, o2) -> o1.getName().length() - o2.getName().length()
        });*/
        Arrays.sort(persons,
                (o1, o2) -> o1.getName().length() - o2.getName().length()
        );


        Function<Integer, Integer> square = (x) -> x * x;
        Function<Integer, String> intToString = x -> String.valueOf(x);
        Function<String, Integer> strToInt = s -> Integer.parseInt(s);

        Predicate<Integer> predicate = (x) -> x == 2;


        /*
          у нас есть 1000 чисел
          1) мы хотим их отфильтровать по четности, оставить только больше 50
          2) возвести в квадрат
          3) вычесть 5
          4) распечатать
         */

        final long start1 = System.currentTimeMillis();

        ArrayList<Integer> array = new ArrayList<>();
        Random generator = new Random();

        for (int i = 0; i < 1000; i++) {
            int newNumber = generator.nextInt(0, 1000);
            array.add(newNumber);
        }
        ArrayList<Integer> array2 = new ArrayList<>();

        for (int i = 0; i < array.size(); i++) {
            if (array.get(i) % 2 == 0 && array.get(i) > 50) {
                int toAdd = array.get(i) * array.get(i) - 5;
                array2.add(toAdd);
            }
        }

        for (int i = 0; i < array2.size(); i++) {
            System.out.println(array2);
        }

        final long end1 = System.currentTimeMillis();


        final long start2 = System.currentTimeMillis();
        Stream.generate(() -> generator.nextInt(0, 1000))
                .limit(1000)
                .filter(number -> number % 2 == 0)
                .filter(number -> number > 50)
                .map(number -> number * number)
                .map(number -> number - 5)
                .forEach(System.out::println);
//                .forEach(number -> System.out.println(number));
        final long end2 = System.currentTimeMillis();


        System.out.println("2 vs 1: " + (end2 - start2) + " vs " + (end1 - start1));
        System.out.println("2 - 1: " + ((end2 - start2) - (end1 - start1)));

        Optional<Integer> optionalInt = Optional.of(1);

        optionalInt.isEmpty(); // проверяет, лежит ли внутри налл
        optionalInt.isPresent(); // проверяет, лежит ли внутри не налл

        optionalInt.get(); // получить значение

        optionalInt.orElse(15); // если налл, то верни то, что внутри orElse
        optionalInt.orElseThrow(() -> {
            return new RuntimeException("Миша сдал экзамен");
        }); // если налл, то выбрось исключение

        final List<Integer> collect = List
                .of(
                        1, 2, 3, 4, 5, 6, 7, 8, 9, 10
                )
                .stream()
                .filter(x -> x > 0) // отфильтровать по критерию
                .limit(15) // взять N штук
                .distinct() // выбрать только уникальные
//                .findFirst();// найти первый
                .peek(elem -> System.out.println(elem)) // применяет функцию для каждого элемента, но является нетерминальной операцией
                .map(x -> x * 5)
                .map(x -> x + 7)
//                .toList()
//                .collect(Collectors.toUnmodifiableList())
                .collect(
                        Collectors.toList()
                );/* .forEach((x) -> {
                    System.out.println(x);
                })*/

    }
}
