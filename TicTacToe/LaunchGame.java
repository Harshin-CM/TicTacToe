import java.util.Scanner;

class TicTacToeDemo {

        static char[][] board;

        public TicTacToeDemo() {
                board = new char[3][3];
                initBoard();
        }

        public void initBoard() {
                for (int i = 0; i < board.length; i++) {
                        for (int j = 0; j < board[i].length; j++) {
                                board[i][j] = ' ';
                        }
                }
        }

        public static void displayBoard() {
                System.out.println("-------------");
                for (int i = 0; i < board.length; i++) {
                        System.out.print("| ");
                        for (int j = 0; j < board[i].length; j++) {
                                System.out.print(board[i][j] + " | ");
                        }
                        System.out.println();
                        System.out.println("-------------");
                }
        }

        public static void placeMark(int row, int col, char mark) {
                if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
                        board[row][col] = mark;
                } else {
                        System.out.print("Invalid input");
                }
        }

        public boolean checkColWin() {
                for (int j = 0; j <= 2; j++) {
                        if (board[0][j] != ' ' && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                                return true;
                        }
                }
                return false;
        }

        public boolean checkRowWin() {
                for (int i = 0; i <= 2; i++) {
                        if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                                return true;
                        }
                }
                return false;
        }

        public boolean checkdiagonalWin() {
                if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
                        return true;
                }
                if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
                        return true;
                }
                return false;
        }

        public boolean isBoardFull() {
                for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                                if (board[i][j] == ' ') {
                                        return false;
                                }
                        }
                }
                return true;
        }

}

class HumanPlayer {
        String name;
        char mark;
        private final Scanner scanner;

        HumanPlayer(String name, char mark, Scanner scanner) {
                this.name = name;
                this.mark = mark;
                this.scanner = scanner;
        }

        public void move() {
                int row, col;
                do {
                        System.out.println("Enter row and col (0-2 0-2):");
                        while (!scanner.hasNextInt()) {
                                scanner.next();
                        }
                        row = scanner.nextInt();
                        while (!scanner.hasNextInt()) {
                                scanner.next();
                        }
                        col = scanner.nextInt();
                } while (!isValidMove(row, col));
                TicTacToeDemo.placeMark(row, col, mark);
        }

        boolean isValidMove(int row, int col) {
                if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
                        if (TicTacToeDemo.board[row][col] == ' ') {
                                return true;
                        }
                }
                return false;
        }
}

class ComputerPlayer {
        String name;
        char mark;
        private final java.util.Random random = new java.util.Random();

        ComputerPlayer(String name, char mark) {
                this.name = name;
                this.mark = mark;
        }

        public void move() {
                int row = -1, col = -1;
                int attempts = 0;
                while (true) {
                        row = random.nextInt(3);
                        col = random.nextInt(3);
                        if (TicTacToeDemo.board[row][col] == ' ') {
                                break;
                        }
                        attempts++;
                        if (attempts > 100) {
                                for (int i = 0; i < 3; i++) {
                                        for (int j = 0; j < 3; j++) {
                                                if (TicTacToeDemo.board[i][j] == ' ') {
                                                        row = i;
                                                        col = j;
                                                        i = 3;
                                                        break;
                                                }
                                        }
                                }
                                break;
                        }
                }
                TicTacToeDemo.placeMark(row, col, mark);
                System.out.println(name + " played: " + row + " " + col);
        }
}

public class LaunchGame {
        public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);
                while (true) {
                        TicTacToeDemo demo = new TicTacToeDemo();
                        System.out.println("Choose mode: 1) Human vs Human  2) Human vs Computer");
                        int mode = readInt(scanner);
                        Object player1;
                        Object player2;
                        if (mode == 2) {
                                player1 = new HumanPlayer("You", 'X', scanner);
                                player2 = new ComputerPlayer("Computer", 'O');
                        } else {
                                player1 = new HumanPlayer("Player 1", 'X', scanner);
                                player2 = new HumanPlayer("Player 2", 'O', scanner);
                        }

                        TicTacToeDemo.displayBoard();

                        boolean playerOneTurn = true;
                        while (true) {
                                if (playerOneTurn) {
                                        System.out.println(getName(player1) + "'s turn (" + getMark(player1) + ")");
                                        move(player1);
                                } else {
                                        System.out.println(getName(player2) + "'s turn (" + getMark(player2) + ")");
                                        move(player2);
                                }
                                TicTacToeDemo.displayBoard();

                                if (demo.checkRowWin() || demo.checkColWin() || demo.checkdiagonalWin()) {
                                        System.out.println((playerOneTurn ? getName(player1) : getName(player2))
                                                        + " wins!");
                                        break;
                                }

                                if (demo.isBoardFull()) {
                                        System.out.println("It's a draw!");
                                        break;
                                }

                                playerOneTurn = !playerOneTurn;
                        }

                        System.out.println("Play again? (y/n)");
                        String again = scanner.next().trim().toLowerCase();
                        if (!again.equals("y") && !again.equals("yes")) {
                                break;
                        }
                }
                scanner.close();
        }

        private static int readInt(Scanner scanner) {
                while (!scanner.hasNextInt()) {
                        scanner.next();
                }
                return scanner.nextInt();
        }

        private static void move(Object player) {
                if (player instanceof HumanPlayer) {
                        ((HumanPlayer) player).move();
                } else if (player instanceof ComputerPlayer) {
                        ((ComputerPlayer) player).move();
                }
        }

        private static char getMark(Object player) {
                if (player instanceof HumanPlayer)
                        return ((HumanPlayer) player).mark;
                return ((ComputerPlayer) player).mark;
        }

        private static String getName(Object player) {
                if (player instanceof HumanPlayer)
                        return ((HumanPlayer) player).name;
                return ((ComputerPlayer) player).name;
        }
}
