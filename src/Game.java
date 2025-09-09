import java.util.Deque;
import java.util.LinkedList;

public class Game {
    Board board;
    Dice dice;
    Deque<Player>playersList = new LinkedList<>();
    Player winner;

    public Game(Dice dice) {
        this.dice = dice;
    }
    public Game() {

       initializeGame();
    }

    private void initializeGame() {
       this.board = new Board(10, 5,4);
       this.dice = new Dice(1);
       winner = null;
       addPlayers();
    }

    private void addPlayers() {

        Player player1 = new Player(0,"p1");
        Player player2 = new Player(0, "p2");
        playersList.add(player1);
        playersList.add(player2);
    }

    public void startGame() {
        while(winner == null) {
           Player playerTurn = findPlayerTurn();
           System.out.println("Player turn is: "+playerTurn.id + "Player Current Position is : " + playerTurn.currentPosition);

           int diceNumber = dice.rollDice();

           int playNewPosition = playerTurn.currentPosition+diceNumber;
           playNewPosition = jumpCheck(playNewPosition);
           playerTurn.currentPosition = playNewPosition;

           System.out.println("Player Turn is: "+ playerTurn.id + "Player new Position is: "+ playNewPosition);

           if(playNewPosition >= board.cells.length*board.cells.length-1) {
               winner = playerTurn;
           }

        }
        System.out.println("WINNER IS:" + winner.id);
    }

    private Player findPlayerTurn() {
        Player playerTurn = playersList.removeFirst();
        playersList.addLast(playerTurn);
        return playerTurn;
    }


    private int jumpCheck (int playerNewPosition) {
        int finalCell = board.cells.length * board.cells.length - 1;
          if (playerNewPosition >= finalCell){
              return finalCell;
          }
          Cell cell = board.getCell(playerNewPosition);

        if (cell.jump != null && cell.jump.start == playerNewPosition) {
            String jumpBy = (cell.jump.start < cell.jump.end) ? "ladder" : "snake";
            System.out.println("jump done by: " + jumpBy + " from " + cell.jump.start + " to " + cell.jump.end);
            return cell.jump.end;
        }

        return playerNewPosition;
    }
}
