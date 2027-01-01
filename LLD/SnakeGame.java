/*
Requirements

- Snake can move across all 4 directions
- On Eating food snake length should increase
- Food Can generate on any random location in board
- If snake collide in boundary or bite himself/herself game over
- On Eating food game score increase

*/

enum Direction{
    UP, Left, Right, Down
}

class Cell{
    int x,y;

    Cell(int x, int y){
        x=x;
        y=y;
    }

    boolean isSame(Cell cell){
        return this.x==cell.x && this
    }
}

class Snake{
    Deque<Cell> body;
    Direction dir;

    Snake(int x, int y){
        body=new ArrayList<>();
        body.addFirst(new Cell(x,y));
        dir=Direction.Right;
    }

    void move(Direction newDirection){

    }

    Cell getSnakeHead(){
        return body.peekFirst();
    }

    void setDirection(Direction newDirection){
        if(dir==Direction.UP && newDirection==Direction.Down) return;
        // similiarly for remaing direction

        dir=newDirection;
    }

    Cell getNextHead(){
        Cell head=getHead();
        int x=head.x;
        int y=head.y;

        if(dir==Direction.UP){
            x--;
            break;
        }
        // sim other dir

        return new Cell(x,y);
    }

    void move(Cell nextHead, boolean ateFood){
        body.addFirst(nextHead);
        if(!ateFood) body.removeLast();
    }
}

class Board{
    int row,col;

    Board(int row, int col){
        row=row;
        col=col;
    }

    boolean isInside(Cell cell){
        return cell.x>=0 && cell<row && cell.y>=0 && cell.y<col;
    }
}


interface FoodGenerator{
    Cell generateFood(Board board, Snake snakeBody);
}

class RandomFoodGenerator implements FoodGenerator{

    Random random=new Random();

    Cell generateFood(Board board, Snake snakeBody){

    }
}

class Game{
    Board board;
    Snake snake;
    Cell food;
    int score;
    boolean isGameOver;
    FoodGenerator foodGenerator;

    Game(int row, int col, FoodGenerator generator){
        board=new Board(row,col);
        foodGenerator=generator;
        score=0;
        isGameOver=false;
        food=foodGenerator.generateFood(board,snake);
    }

    void play(){

    }
}