public class Interfaces {
    public static void main(String args[]) {
        Queen q = new Queen();
        q.moves();
    }
}

interface chessPlayer {
    void moves(); //This is public, abstract & without implementation
}

class Queen implements chessPlayer {
    public void moves() {
        System.out.println("up, down, left, right, diagonal( in all 4 dirns)");
    }
} 

class Rock implements chessPlayer {
    public void moves() {
        System.out.println("up, down, left, right");
    }
}

class King implements chessPlayer {
    public void moves() {
        System.out.println("up, down, left, right, diagonal (by 1 steps)");
    }
}