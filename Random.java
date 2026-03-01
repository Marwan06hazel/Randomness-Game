import java.util.Scanner;

class Player{
    int health = 20;
    void increase(int x) { health += x; if (health > 20) health = 20; System.out.println("MAX");}
    void decrease(int x) { health -= x; if (health < 0) health = 0;}
    boolean IsDead(){ return health <= 0;}
}

class Dice{
    Random random = new Random();
    int roll(){ return random.nextInt(1,7);}
}

class Game {
    Scanner scanner;
    Random random = new Random();

    Player player = new Player();
    Player enemy = new Player();
    Dice dice = new Dice();

    void start(){
        scanner = new Scanner(System.in);
        int threshold = 0;

        System.out.println("\nYour Health is: " + player.health);
        System.out.println("\nYour Enemy Health is: " + enemy.health);

        while (!player.IsDead() && !enemy.IsDead()){
            threshold++;
            if (threshold > 1) {
                System.out.println("\nYour Health is: " + player.health);
                System.out.println("\nYour Enemy Health is: " + enemy.health);
                waitForEnter();
            }

            int roll = dice.roll();
            Rolling(roll);
        }

        if (player.IsDead()){
            System.out.println("\nYOU ARE DEAD!☠️");
        }
        else if (enemy.IsDead()){
            System.out.println("\nYOU WON!🏁");
        }
        scanner.close();
    }

    void Rolling(int roll){
        System.out.println("\nPlaying the Dice....");
        System.out.println("\nThe Number is: " + roll);

        switch(roll){
            case (1) -> RandomGates1();
            case (2) -> Point2();
            case (3) -> mathMiniGame();
            case (4) -> plusMinus();
            case (5) -> ScrambleLettersMiniGame();
            case (6) -> Punishment();
            case (0) -> AbsoluteGame();
        }
    }

    void RandomGates1(){
        System.out.println("\nChoose one Gate: 1 or 2");

        int InputGate1 = scanner.nextInt();

        if (InputGate1 > 2 || InputGate1 < 1){
            System.out.println("\nNot Existed Gate");
            RandomGates1();
        }

        InputGate1 = random.nextInt(1, 3);

        if (InputGate1 == 1) {
            player.increase(1);
            System.out.println("\nYour Health Boosted +1");
        };
        if (InputGate1 == 2) {
            player.decrease(1);
            System.out.println("\nYour Health Damaged -1");
        }
    }

    void Point2() {
        System.out.println("\nChoose:\n(1) Boost +2 health\n(2) Damage your Enemy -2 health");
        int Input2 = scanner.nextInt();

        if(Input2 > 2 || Input2 < 1){
            System.out.println("\nNot Existed Gate");
            Point2();
        }

        if (Input2 == 1) {
            player.increase(2);
            System.out.println("\nYour Health Boosted +2");
        }
        if (Input2 == 2){
            enemy.decrease(2);
            System.out.println("\nYour Enemy Health Damaged -2");
        }
    }

    void mathMiniGame(){
        int randomMathEquation = random.nextInt(1,21);

        if (randomMathEquation == 1) System.out.print("\n8 + 6 × (3² - 5) ÷ 2 = ?\n");
        else if (randomMathEquation == 2) System.out.print("\n5 + 7 × (2³ - 3) ÷ 1 = ?\n");
        else if (randomMathEquation == 3) System.out.print("\n10 + (5² ÷ 5) × 3 = ?\n");
        else if (randomMathEquation == 4) System.out.print("\n(8 + 2) × 3² ÷ 3 = ?\n");
        else if (randomMathEquation == 5) System.out.print("\n7 × (4 + 2²) - 5 = ?\n");
        else if (randomMathEquation == 6) System.out.print("\n(15 ÷ 3) + 2 × (6 - 4) = ?\n");
        else if (randomMathEquation == 7) System.out.print("\n9 + 3 × (5² - 16) ÷ 1 = ?\n");
        else if (randomMathEquation == 8) System.out.print("\n20 ÷ (2 × 2) + 5³ ÷ 25 = ?\n");
        else if (randomMathEquation == 9) System.out.print("\n(6 + 4) × (3 + 2) ÷ 1 = ?\n");
        else if (randomMathEquation == 10) System.out.print("\n8 × (2² + 1) - 7 ÷ 1 = ?\n");
        else if (randomMathEquation == 11) System.out.print("\n14 - (3 × 3) + 5² ÷ 5 = ?\n");
        else if (randomMathEquation == 12) System.out.print("\n2³ × (4 + 1) - 6 ÷ 1 = ?\n");
        else if (randomMathEquation == 13) System.out.print("\n(10 - 2) × (3 + 1) ÷ 1 = ?\n");
        else if (randomMathEquation == 14) System.out.print("\n5² + 6 × (3 - 1) ÷ 1 = ?\n");
        else if (randomMathEquation == 15) System.out.print("\n18 ÷ (3 × 2) + 4² - 2 = ?\n");
        else if (randomMathEquation == 16) System.out.print("\n7 × (2³ - 3) + 8 ÷ 1 = ?\n");
        else if (randomMathEquation == 17) System.out.print("\n(5 + 3)² ÷ 2 - 6 = ?\n");
        else if (randomMathEquation == 18) System.out.print("\n12 ÷ (2²) + 7 × 2 = ?\n");
        else if (randomMathEquation == 19) System.out.print("\n9 × (3 + 2) - 5² ÷ 1 = ?\n");
        else if (randomMathEquation == 20) System.out.print("\n(6 + 4² ÷ 2) × 2 - 3 = ?\n");

        int Answer3 = scanner.nextInt();

        if ((randomMathEquation == 1 && Answer3 == 20) ||
            (randomMathEquation == 2 && Answer3 == 40) ||
            (randomMathEquation == 3 && Answer3 == 25) ||
            (randomMathEquation == 4 && Answer3 == 30) ||
            (randomMathEquation == 5 && Answer3 == 51) ||
            (randomMathEquation == 6 && Answer3 == 9) ||
            (randomMathEquation == 7 && Answer3 == 36) ||
            (randomMathEquation == 8 && Answer3 == 10) ||
            (randomMathEquation == 9 && Answer3 == 50) ||
            (randomMathEquation == 10 && Answer3 == 33) ||
            (randomMathEquation == 11 && Answer3 == 10) ||
            (randomMathEquation == 12 && Answer3 == 34) ||
            (randomMathEquation == 13 && Answer3 == 32) ||
            (randomMathEquation == 14 && Answer3 == 37) ||
            (randomMathEquation == 15 && Answer3 == 17) ||
            (randomMathEquation == 16 && Answer3 == 43) ||
            (randomMathEquation == 17 && Answer3 == 26) ||
            (randomMathEquation == 18 && Answer3 == 17) ||
            (randomMathEquation == 19 && Answer3 == 20) ||
            (randomMathEquation == 20 && Answer3 == 25))
        {
            player.increase(3);
            System.out.println("\nYour Health Boosted +3");
        }
        else {
            player.decrease(3);
            System.out.println("\nWrong Answer!🥺");
            System.out.println("\nYour Health Damaged -3");
        }
    }

    void plusMinus(){
        player.increase(2);
        enemy.decrease(2);
        System.out.println("\nYour Health Boosted +2 And Your Enemy Health Damaged -2");
    }

    void ScrambleLettersMiniGame(){
        int randomWord = random.nextInt(1,21);

        if (randomWord == 1) System.out.print("\nWhat is the Word? 'R E P A P'\n");
        else if (randomWord == 2) System.out.print("\nWhat is the Word? 'T C A'\n");
        else if (randomWord == 3) System.out.print("\nWhat is the Word? 'A N R B I'\n");
        else if (randomWord == 4) System.out.print("\nWhat is the Word? 'E T R E'\n");
        else if (randomWord == 5) System.out.print("\nWhat is the Word? 'K B O O'\n");
        else if (randomWord == 6) System.out.print("\nWhat is the Word? 'P L E P A'\n");
        else if (randomWord == 7) System.out.print("\nWhat is the Word? 'S O U H E'\n");
        else if (randomWord == 8) System.out.print("\nWhat is the Word? 'W O N D I W'\n");
        else if (randomWord == 9) System.out.print("\nWhat is the Word? 'H I R A C'\n");
        else if (randomWord == 10) System.out.print("\nWhat is the Word? 'B A T L E'\n");
        else if (randomWord == 11) System.out.print("\nWhat is the Word? 'C I S U M'\n");
        else if (randomWord == 12) System.out.print("\nWhat is the Word? 'T E R A W'\n");
        else if (randomWord == 13) System.out.print("\nWhat is the Word? 'L L O H E'\n");
        else if (randomWord == 14) System.out.print("\nWhat is the Word? 'W E L O L Y'\n");
        else if (randomWord == 15) System.out.print("\nWhat is the Word? 'E L P Z U Z'\n");
        else if (randomWord == 16) System.out.print("\nWhat is the Word? 'E H S O'\n");
        else if (randomWord == 17) System.out.print("\nWhat is the Word? 'R G A E'\n");
        else if (randomWord == 18) System.out.print("\nWhat is the Word? 'R A C'\n");
        else if (randomWord == 19) System.out.print("\nWhat is the Word? 'A T R'\n");
        else if (randomWord == 20) System.out.print("\nWhat is the Word? 'L P C I I E R P N'\n");

        scanner.nextLine();
        String Answer5 = scanner.nextLine();
        Answer5 = Answer5.replace(" ", "").toUpperCase();;

        if ((randomWord == 1 && Answer5.equals("PAPER")) ||
                (randomWord == 2 && Answer5.equals("CAT")) ||
                (randomWord == 3 && Answer5.equals("BRAIN")) ||
                (randomWord == 4 && Answer5.equals("TREE")) ||
                (randomWord == 5 && Answer5.equals("BOOK")) ||
                (randomWord == 6 && Answer5.equals("APPLE")) ||
                (randomWord == 7 && Answer5.equals("HOUSE")) ||
                (randomWord == 8 && Answer5.equals("WINDOW")) ||
                (randomWord == 9 && Answer5.equals("CHAIR")) ||
                (randomWord == 10 && Answer5.equals("TABLE")) ||
                (randomWord == 11 && Answer5.equals("MUSIC")) ||
                (randomWord == 12 && Answer5.equals("WATER")) ||
                (randomWord == 13 && Answer5.equals("HELLO")) ||
                (randomWord == 14 && Answer5.equals("YELLOW")) ||
                (randomWord == 15 && Answer5.equals("PUZZLE")) ||
                (randomWord == 16 && Answer5.equals("SHOE")) ||
                (randomWord == 17 && Answer5.equals("RAGE")) ||
                (randomWord == 18 && Answer5.equals("CAR")) ||
                (randomWord == 19 && Answer5.equals("RAT")) ||
                (randomWord == 20 && Answer5.equals("PRINCIPLE")))
        {
            enemy.decrease(5);
            System.out.println("\nYour Enemy Health Damaged -5");
        }
        else {
            enemy.increase(5);
            System.out.println("\nWrong Answer!🥺");
            System.out.println("\nYour Enemy Health Boosted +5");
        }
    }

    void Punishment(){
        int randomPunishment = random.nextInt(1,3);
        if (randomPunishment == 1){
            enemy.increase(6);
            System.out.println("\nYour Enemy Health Boosted +6");
        }
        if (randomPunishment == 2){
            player.decrease(6);
            System.out.println("\nYour Health Damaged -6");
        }
    }

    void AbsoluteGame(){
        int RareProb = random.nextInt(1,11);
        if (RareProb == 7) {
            System.out.println("\nChoose one Gate: 1 or 2");
            System.out.println("\nIt Is a Life or Death Choice");

            int AbsoluteGame = scanner.nextInt();

            if (AbsoluteGame > 2 || AbsoluteGame < 1) {
                System.out.println("\nNot Existed Gate");
                RandomGates1();
            }

            AbsoluteGame = random.nextInt(1, 3);
            if (AbsoluteGame == 1) enemy.decrease(20);
            if (AbsoluteGame == 2) player.decrease(20);
        }
        else{
            int roll = dice.roll();
            Rolling(roll);
        }
    }
}

void waitForEnter() {
    System.out.println("\nPress ENTER to continue...");

    try {
        while (System.in.available() > 0) {
            System.in.read();
        }
        System.in.read();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

void main() {
    System.out.println("""
===== GAME RULES =====
- You and your enemy start with 20 health.
- Each turn, a dice is rolled automatically.
- The dice result triggers a random challenge or event.
- Some events increase your health.
- Some events damage the enemy.
- Some events involve mini-games or choices.
- Health cannot go above 20 or below 0.
- If your health reaches 0, you lose.
- If the enemy's health reaches 0, you win.
======================
Good luck!
""");
    waitForEnter();
    Game game = new Game();
    game.start();
}