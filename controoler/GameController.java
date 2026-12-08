package controoler;

import model.Gaime;
import view.GameView;

public class GameController {
 model.Gaime game;
 view.GameView gameview;

    public GameController(){
        game=new Gaime();
        gameview=new GameView();
    }
    
    public void start(){
        
       do{
        int i= gameview.getRow();
        int j=gameview.getColumn();
           
            if(!game.makeMove(i,j)){            
                  
                continue;
            }
            gameview.printBorad(game.getboard());
            if(game.chekWin() ){
                
                    gameview.showResult(true,game.getCurrentSymbol());
                    break;
            
            }
            if (game.isDrow()) {
                gameview.showResult(false, game.getCurrentSymbol());
                break;
            }
            
        }while(true);
    }


}
