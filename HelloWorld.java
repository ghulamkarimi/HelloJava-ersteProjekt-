import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        int alter = 30;
        double gehalt = 2000;
        String name = "Max Mustermann";
        System.out.println("Name: " + name);
        System.out.println("Alter: " + alter);
        System.out.println("Gehalt: " + gehalt);

        double a = 5.6;
        double b = 6.9;
        double summe = a + b;
        double differenz = a - b;
        double produkt = a * b;
        double quotient = a / b;

        System.out.println("Summe: " + summe);
        System.out.println("Differenz: " + differenz);
        System.out.println("Produkt: " + produkt);
        System.out.println("Quotient: " + quotient);

    }
}

// Scanner = ein Werkzeug, das Eingaben liest und in verwertbare Daten
// umwandelt.
// Hier benutzt du den Scanner, um Daten vom Benutzer am Bildschirm zu
// bekommen.Ohne Scanner müsste man in Java z. B. Dateien oder Argumente aus der
// Kommandozeile verwenden – das wäre zu kompliziert.

class MeineKlasse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Gib deinen Namen hier");
        String name = sc.nextLine();

        System.out.println("Gib dein Alter hier");
        int alter = sc.nextInt();

        System.out.println("Gib dein Gehalt hier");
        double gehalt = sc.nextDouble();

        System.out.println("--- Zusammenfassung----");
        System.out.println("Name: " + name);
        System.out.println("Alter: " + alter);
        System.out.println("Gehalt: " + gehalt + " Euro");
        double steuer = gehalt * 0.2;
        System.out.println("Zu zahlende Steuer: " + steuer + " Euro");
        sc.close();
    }
}



//Achtung: i ist hier nicht der Schleifenzäher, sondern der Wert des Array in einem Element des Arrays.
class ForEachProgramm {
    public static void main(String[] args) {
       int[] myIntegerArray = 
               new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 1000 };
         for (int i : myIntegerArray) {
              System.out.println(
                "Array an der aktuellen Stelle = " + i
              );
         }
    }
}

class Worte {
    public static void main(String[] args) {
        char[] wortEins = { 'H', 'e', 'l', 'l', 'o', ' ', 'W', 'o', 'r', 'l', 'd', '!' };
        for (int i = 0; i < wortEins.length; i++) {
            if (wortEins[i] == 'e') {
                wortEins[i] = 'ä';
            }
        }
        System.out.println(wortEins);
    }
} 

class ZahlenBis100 {
    public static void main(String[] args) {
        int[] zahlen = new int[100];
        for (int i = 0; i < 100; i++) {
            zahlen[i] = i + 1;
        }
        for (int i = 0; i < zahlen.length; i++) {
            System.out.println(zahlen[i]);
        }
    }
}

class ZahlenBis1010 {
    public static void main(String[] args) {
        int [] zahlen = new int[10];
         for (int i =0; i < zahlen.length; i++){
               zahlen[i] = 1000 +i;
         }
   for (int i = 0; i< zahlen.length;  i++) {
       System.out.println("index " + i + ": " + zahlen[i]);
   }
    } 
}

  class Main {
    public static void main(String[] args) {

        int[] zahlen = {1, 7, 14, 21, 28, 35, 42, 49, 56, 63, 70};

        int summe = 0;

        // 1 Summe berechnen
        for (int i = 0; i < zahlen.length; i++) {
            summe += zahlen[i];
        }

        // 2 Durchschnitt berechnen
        double durchschnitt = (double) summe / zahlen.length;

        System.out.println("Durchschnitt: " + durchschnitt);
        System.out.println("Zahlen über dem Durchschnitt:");
        // 3 Werte über dem Durchschnitt ausgeben
        for (int i = 0; i < zahlen.length; i++) {
            if (zahlen[i] > durchschnitt) {
                System.out.println(zahlen[i]);
            }
        }
    }
}
