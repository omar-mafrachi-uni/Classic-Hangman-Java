public class GBoard {
    private char[][] board = new char[3][3];


    public GBoard() {
        //Loops through the rows
        char ch = "1";
        for (int i = 0; i < 3; i++) {
            //Loops through the columns
            for (int j = 0; j < 3; j++) {
                board[i][j] = ch++;
            }
        }
    }

    public void display_board() {
        System.out.println(this);
    }



    //Returns the current location on the board
    public char get(int i, int j) {
        return board[i][j];
    }


















}
