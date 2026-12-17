package baekjoon;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class b1620 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pokemonCount = sc.nextInt();
        int questionCount = sc.nextInt();
        sc.nextLine();

        Map<Integer, String> pictorialToNumber = new HashMap<>();
        Map<String, Integer> pictorialToName = new HashMap<>();

        for (int i = 1; i <= pokemonCount; i++) {
            String pokemonName = sc.nextLine();

            pictorialToNumber.put(i, pokemonName);
            pictorialToName.put(pokemonName, i);
        }

        for (int i = 0; i < questionCount; i++) {
            String question = sc.nextLine();

            try {
                int index = Integer.parseInt(question);
                System.out.println(pictorialToNumber.get(index));
                continue;
            } catch (NumberFormatException ignore){
            }

            System.out.println(pictorialToName.get(question)); 
        }
    }
}