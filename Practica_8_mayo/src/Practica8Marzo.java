import java.util.List;
import java.util.stream.Collectors;

public class Practica8Marzo {
    public static void main(String[] args) {

        // Ejercicio 1
        List<Integer> numberList = List.of(2, 3, 4, 2, 6, 5, 8, 4);
        List<Integer> squareList = numberList.stream()
                .filter(n -> n > 2 && n % 2 == 0)
                .map(n -> n * n)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Ejercicio 1: " + squareList);

        // Ejercicio 2
        List<String> nameList = List.of("Ana", "Roberto", "Luisa", "Ana", "Carlos", "Roberto", "Sol");
        List<String> processedNames = nameList.stream()
                .filter(nombre -> nombre.length() > 4)
                .map(String::toUpperCase)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Ejercicio 2: " + processedNames);

        // Ejercicio 3
        List<String> emailList = List.of("user@google.com", "admin@yahoo.es", "dev@google.com", "info@site.org", "contact@amazon.com");
        List<String> domainList = emailList.stream()
                .filter(email -> email.endsWith(".com"))
                .map(email -> email.substring(email.indexOf('@') + 1))
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Ejercicio 3: " + domainList);

        // Ejercicio 4
        List<String> palabras = List.of("Java", "Stream", "Code", "Java", "Web");
        List<Integer> longitudes = palabras.stream()
                .map(p -> p.length())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Ejercicio 4: " + longitudes);

        // Ejercicio 5
        List<Integer> numeros = List.of(2, 3, 2, 5, 3);
        List<Integer> cuadrados = numeros.stream()
                .map(n -> n * n)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Ejercicio 5: " + cuadrados);

        // Ejercicio 6
        List<String> emails = List.of("User@Test.com", "admin@test.com", "USER@TEST.COM");
        List<String> emailsNormalizados = emails.stream()
                .map(String::toLowerCase)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Ejercicio 6: " + emailsNormalizados);
    }
}
