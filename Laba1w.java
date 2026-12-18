import java.util.Scanner;

public class Laba1w {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Vvedite stroku: ");
        String text = scanner.nextLine();
        
        System.out.println("\nSlova, nachinayushchiesya i okanchivayushchiesya odnoj i toj zhe bukvoj:");
        
        // Razbivaem stroku na slova po probel'nym simvolam
        String[] words = text.split("\\s+");
        
        boolean found = false;
        
        for (String word : words) {
            // Propuskaem pustye slova
            if (word.isEmpty()) {
                continue;
            }
            
            // Beryom pervuyu i poslednyuyu bukvy v nizhnem registre
            char firstChar = Character.toLowerCase(word.charAt(0));
            char lastChar = Character.toLowerCase(word.charAt(word.length() - 1));
            
            // Proveryaem: bukva li eto i sovpadayut li pervaya i poslednyaya
            if (Character.isLetter(firstChar) && firstChar == lastChar) {
                System.out.println(word);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("Takih slov ne najdeno.");
        }
        
        scanner.close();
    }
}