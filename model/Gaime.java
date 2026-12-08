package model;

public class Gaime {
  static  int symbol=0;
   Board b=new Board();  
    public boolean makeMove(int i ,int j){
        
        if (b.getCell(i , j) == ' ') {
            b.setBoard(i ,j , getCurrentSymbol());    
            if(chekWin()){  
             return true;
  
            }
            symbol++;
            return true;
            
        }
        System.out.println("Enter agin the [ ]is full");
        return  false;
    }

    public char getCurrentSymbol(){
        
        return  (symbol%2==0)?'x':'o';
    }
    
    public boolean chekWin(){
        
        if (symbol>=4 && checkWinner()){
            return true;
        
        
         }
        return  false;
    }
 
    public boolean checkWinner(){ // idet name method 
        char grid[][]=b.getBoard();

        if(grid[1][1] != ' '){
            
              if(grid[1][1]==grid[0][0] && grid[1][1]==grid[2][2]){
              return true;
              }else if(grid[1][1] ==grid[0][2] && grid[1][1]==grid[2][0]){
                  return true;
              }else if(grid[1][1]==grid[0][1] && grid[1][1]==grid[2][1]){
                  return true;
              }else if(grid[1][1]==grid[1][0] && grid[1][1]==grid[1][2]){
                   return true;
              }
        }
        
        if( grid[0][0]!=' '){
            
             if(grid[0][0]==grid[0][1] && grid[0][0]==grid[0][2]){
               return true;
             }else if(grid[0][0]==grid[1][0] && grid[0][0]==grid[2][0]){
               return true;
             }
        }
        
        if(grid[2][2]!= ' '){
                if(grid[2][2]==grid[2][0] && grid[2][2]==grid[2][1]) {
                    return true;
                }else if(grid[2][2]==grid[0][2] && grid[2][2]==grid[1][2] ){
                    return true;
                }
        }
     return false;
     
     }
       
    public boolean isDrow(){      
        return symbol>8;    
    }
     public char[][] getboard(){
        return b.getBoard();
     }


}
