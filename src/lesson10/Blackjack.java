package lesson10;

import java.util.ArrayList;
import java.util.Scanner;

//public class Blackjack {
//    private Deck deck = new Deck();
//    private Dealer dealer = new Dealer();
//    private ArrayList<Player> players = new ArrayList<>();
//    private Scanner scanner = new Scanner(System.in);
//
//    public void start() {
//        System.out.println("Приветствуем вас в игре блэк джек! Укажите количество игроков от 1 до 5: ");
//        int playersQuantity = scanner.nextInt();
//        while (playersQuantity < 1 || playersQuantity > 5) {
//            System.out.println("Нельзя создать игру на " + playersQuantity + " игроков. Укажите количество игроков от 1 до 5:");
//            playersQuantity = scanner.nextInt();
//        }
//        scanner.nextLine();
//
//        //1 - создание игроков;
//        players.add(dealer);
//        for (int playerNumber = 1; playerNumber <= playersQuantity; playerNumber++) {
//            System.out.println("Игрок " + playerNumber + ", введите свое имя:");
//            players.add(new Player(scanner.nextLine()));
//        }
//
//        //2 - раздать всем по 2 карты;
//        for (Player player : players) {
//            player.addCard(deck.getRandomCard());
//            player.addCard(deck.getRandomCard());
//        }
//
//        //3 - раздать все остальные карты;
//        for (Player player : players) {
//            while (player.doYouNeedMoreCards()) {
//                player.addCard(deck.getRandomCard());
//            }
//        }
//
//        //4 - напечатать у кого сколько очков;
//        for (Player player : players) {
//            System.out.printf("Игрок %s, набрал %d очков\n", player.getName(), player.getPoints());
//        }
//
//        //5 - определить и объявить победителя.
//        int maxPoints = 0;
//        for (Player player : players) {
//            int playerPoints = player.getPoints();
//            if (playerPoints > maxPoints && playerPoints <= 21) {
//                maxPoints = player.getPoints();
//            }
//        }
//
//        //Проверяем, что дилер не набрал победный максимум
//        if (dealer.getPoints() == maxPoints) {
//            System.out.println("Дилер победил");
//            return;
//        }
//
//        //Выводим всех игроков, которые набрали победный максимум (победителей может быть несколько)
//        for (Player player : players) {
//            if (player.getPoints() == maxPoints) {
//                System.out.printf("Игрок %s выиграл с количеством очков: %d \n", player.getName(), maxPoints);
//            }
//        }
//    }
//}

public class Blackjack {
    private Deck deck = new Deck();
    private Dealer dealer = new Dealer();
    private ArrayList<Player> players = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        welcomeMessage();
        createPlayers(getValidPlayersQuantity());
        playGame();
        showPoints();
        showWinner();
    }

    public void welcomeMessage() {
        System.out.println("Приветствуем вас в игре блэк джек!");
    }

    public int getValidPlayersQuantity() {
        System.out.println("Укажите количество игроков от 1 до 5: ");
        int playersQuantity = scanner.nextInt();
        while (playersQuantity < 1 || playersQuantity > 5) {
            System.out.println("Нельзя создать игру на " + playersQuantity +
                    " игроков. Укажите количество игроков от 1 до 5:");
            playersQuantity = scanner.nextInt();
        }
        scanner.nextLine(); // Очистка
        return playersQuantity;
    }

    public void createPlayers(int playersQuantity) {
        for (int playerNumber = 1; playerNumber <= playersQuantity; playerNumber++) {
            System.out.println("Игрок " + playerNumber + ", введите свое имя:");
            String name = scanner.nextLine();
            players.add(new Player(name));
        }
        players.add(dealer);
    }

    public void playGame() {
        for (Player player : players) {
            dealFirstTwoCards(player);
        }
        for (Player player : players) {
            while (player.doYouNeedMoreCards()) {
                player.addCard(deck.getRandomCard());
            }
        }
    }

    public void dealFirstTwoCards(Player player) {
        player.addCard(deck.getRandomCard());
        player.addCard(deck.getRandomCard());
    }

    public void showPoints() {
        for (Player player : players) {
            System.out.printf("Игрок %s набрал %d очков\n",
                    player.getName(), player.getPoints());
        }
    }

    public int calculateMaxPoints() {
        int maxPoints = 0;
        for (Player player : players) {
            int playerPoints = player.getPoints();
            if (playerPoints > maxPoints && playerPoints <= 21) {
                maxPoints = playerPoints;
            }
        }
        return maxPoints;
    }

    public void showWinner() {
        if (dealer.getPoints() == calculateMaxPoints()) {
            System.out.println("Дилер победил");
            return;
        }
        for (Player player : players) {
            if (player.getPoints() == calculateMaxPoints()) {
                System.out.printf("Игрок %s выиграл с количеством очков: %d\n",
                        player.getName(), calculateMaxPoints());
            } else {
                System.out.println("Победителей нет!");
                return;
            }
        }
    }
}
