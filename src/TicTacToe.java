import java.sql.SQLOutput;
import java.util.Scanner;
public class TicTacToe {
    //Make game board here so it can be accessed by all methods
    private static String[][] board = new String[3][3];
    //main method - game simulated here
    public static void main(String[] args) {
        //Variables you might want to make
        Scanner scan = new Scanner(System.in);
        String player1 = " X ";
        String player2 = " O ";
        int p1row;
        int p1col;
        int p2row;
        int p2col;
        boolean player1Valid = false;
        boolean player2Valid = false;
        boolean gameOver = false;
        boolean playAgain = false;
        clearBoard();
        //This do-while loops allows for multiple games to be played
        do {
            //This do-while loop keeps running while the game is still going
             //Stops once a winner or tie occurs
            clearBoard();
            do {
                player1Valid = false;
                player2Valid = false;
                gameOver = false;
                playAgain = false;
                System.out.println("Welcome to Tic-Tac-Toe!");
                displayBoard();
                //Player 1 - loops until valid move made
                do {
                    System.out.println("Player one");
                    p1row = InputHelper.getRangedInt(scan, "Enter your row (1-3)", 1, 3) -1;
                    p1col = InputHelper.getRangedInt(scan, "Enter your column (1-3", 1, 3) -1;
                    if(isValidMove(p1row, p1col)){
                        player1Valid = true;
                    }
                    if (player1Valid == false){
                        System.out.println("Sorry that spot is taken try again");
                    }
                } while (!player1Valid);
                board[p1row][p1col] = player1;
                displayBoard();
                if(isWin(player1)){
                    gameOver = true;
                    System.out.println("Player One Wins");
                    break;
                }
                if (isTie(player1, player2)){
                    gameOver = true;
                    System.out.println("It is a tie");
                    break;
                }
                else {
                    do {
                        System.out.println("Player Two");
                        p2row = InputHelper.getRangedInt(scan, "Enter your row (1-3)", 1, 3) -1;
                        p2col = InputHelper.getRangedInt(scan, "Enter your column (1-3)", 1, 3) -1;
                        if(isValidMove(p2row, p2col)){
                            player2Valid = true;
                        }
                        if (player2Valid == false){
                            System.out.println("Sorry that spot is taken try again");
                        }
                    } while (!player2Valid);
                    board[p2row][p2col] = player2;
                    displayBoard();
                    if(isWin(player2)){
                        gameOver = true;
                        System.out.println("Player Two Wins");
                    }
                }
            } while (!gameOver);
            playAgain = InputHelper.getYNConfirm(scan, "Would you like to play again (Y or N)");
        } while (playAgain);
    }
    private static void clearBoard(){
        for (int r = 0; r < board.length; r++){
            for(int c = 0; c < board[r].length; c++) {
             board[r][c] = " - ";
            }
        }
    }
    private static void displayBoard(){
        for (int r = 0; r < board.length; r++){
            for(int c = 0; c < board[r].length; c++) {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
    }
    private static boolean isValidMove(int row, int col){
        if(board[row][col].equalsIgnoreCase( " - ")){
            return true;
        }
        return false;
    }
    private static boolean isWin(String player){
        if(isColWin(player) || isRowWin(player) || isDiagonalWin(player)){
            return true;
        }
        return false;
    }
    private static boolean isRowWin(String player){
        for (int r = 0; r < board.length; r++){
            boolean isWin = true;
            for(int c = 0; c < board[r].length; c++) {
                if(!board[r][c].equalsIgnoreCase(player)){
                    isWin = false;
                }
            }
            if(isWin == true){
                return true;
            }
        }
        return false;
    }
    private static boolean isColWin(String player){
        for (int c = 0; c < board[0].length; c++){
            boolean isWin2 = true;
            for(int r = 0; r < board.length; r++) {
                if(!board[r][c].equalsIgnoreCase(player)){
                    isWin2 = false;
                }
            }
            if(isWin2 == true){
                return true;
            }
        }
        return false;
    }
    private static boolean isDiagonalWin(String player){
        if (board[0][2].equalsIgnoreCase(player) && board[1][1].equalsIgnoreCase(player) && board[2][0].equalsIgnoreCase(player)){
            return true;
        }
        if (board[0][0].equalsIgnoreCase(player) && board[1][1].equalsIgnoreCase(player) && board[2][2].equalsIgnoreCase(player)){
            return true;
        }
        return false;
    }
    private static boolean isTie(String player1, String player2){
        for (int c = 0; c < board[0].length; c++){
            for(int r = 0; r < board.length; r++) {
                if(board[r][c].equalsIgnoreCase(" - ")){
                    return false;
                }
            }
        }
        return true;
    }
}
