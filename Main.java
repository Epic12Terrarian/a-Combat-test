import java.util.Scanner;
class Main {
  public static void println(String text) {
    System.out.println(text);
  }
  public static void main(String[] args) {
    System.out.print("\033[H\033[2J"); //This clears the console
    int pokemonRemaining = 0, charizardHP = 0, charizardMax, squirtleHP = 0, squirtleMax = 0, grovyleHP = 0, grovyleMax = 0, characterID = 0, inspiration = 0, inkchoice1 = 0, maxHP = 420, HP = 69;
    String charChoice = "E";
    Scanner input = new Scanner(System.in);
    System.out.println("Choose a class");
    System.out.println("Pokemon Trainer, Inkling, Musician");
    charChoice = input.nextLine();
    if (charChoice.equals("Pokemon Trainer") || charChoice.equals("1") || charChoice.equals("pokemon trainer")) {
      characterID = 1;
      charChoice = "Pokemon Trainer";
      pokemonRemaining = 3;
      charizardHP = 350;
      charizardMax = charizardHP;
      squirtleHP = 150;
      squirtleMax = squirtleHP;
      grovyleHP = 240;
      grovyleMax = grovyleHP;
    }
    if (charChoice.equals("2") || charChoice.equals("Inkling") || charChoice.equals("inkling")) {
      characterID = 2;
      charChoice = "Inkling";
      HP = 300;
      maxHP = HP;
    }
    if (charChoice.equals("3") || charChoice.equals("Musician") || charChoice.equals("musician")) {
      characterID = 3;
      charChoice = "Musician";
      inspiration = 400;
      HP = 250;
      maxHP = HP;
    }
    System.out.print("\033[H\033[2J"); //This clears the console
    System.out.println("You picked " + charChoice);
    
  }
}