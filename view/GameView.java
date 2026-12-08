package view;

import java.util.Scanner;

public class GameView {
    Scanner in=new Scanner (System.in);
    public GameView() {

        System.out.println("['X' & 'O'=>Giam]\n\n");
        System.out.println("plyer[1]=>'X'  plyer[2]=>'O'\n");
        System.out.println("THE Frist number is[row]   THE scand number is[col]");
        System.out.println("--------------------------");
        System.out.println("|  "+"0,0"+"   |  "+"0,1"+"   |  "+"0,2" +" | ");
        System.out.println("--------------------------");
        System.out.println("|  "+"1,0"+"   |  "+"1,1"+"   |  "+"1,2" +" | ");
        System.out.println("---------------------------");
        System.out.println("|  "+"2,0"+"   |  "+"2,1"+"   |  "+"2,2" +" | ");
        System.out.println("-------------------------");
    }
    public int  getVali(String message){
        int num;
        System.out.println(message);
        while (true) {
            if (in.hasNextInt()) {
                num=in.nextInt();
                if (num>=0 && num<=2) {
                    return num;
                }
                    System.out.println("Enter only between 0 - 2");
                
            }else{
                System.out.println("Enter number only: ");
                in.next();
            }
        }
        
    }
    public int getRow(){
        return getVali("Enter Row");
    }
    public int getColumn(){
        return getVali("Enter Column");
    }

    public void printBorad(char board[][]){
             System.out.println("--------------------");
            System.out.println("|  "+board[0][0]+"   |  "+board[0][1]+"   |  "+board[0][2]  +" | ");
            System.out.println("--------------------");
            System.out.println("|  "+board[1][0]+"   |  "+board[1][1]+"   |  "+board[1][2]  +" | ");
            System.out.println("--------------------");
            System.out.println("|  "+board[2][0]+"   |  "+board[2][1]+"   |  "+board[2][2]  +" | ");
            System.out.println("--------------------");
    }

    public void showResult(boolean s, char somply){
       
        if (s) {
            System.out.println("winner:"+ somply);
        }else{
            System.out.println("Drow: ");
            
        }
    }



}
