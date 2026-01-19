import java.util.Scanner;

public class ZeroKataGame{
    public static void showGrid(char grid[]){
        System.out.println();
        System.out.println("     |   |   ");
        System.out.println( "   "+grid[0]+" | "+grid[1]+" | "+grid[2]);
        System.out.println("  ___|___|___");
        System.out.println("     |   |   ");
        System.out.println( "   "+grid[3]+" | "+grid[4]+" | "+grid[5]);
        System.out.println("  ___|___|___");
        System.out.println("     |   |   ");
        System.out.println( "   "+grid[6]+" | "+grid[7]+" | "+grid[8]);
        System.out.println("     |   |   ");
    }

    public static char[] changedGrid(char grid[], int ind, char symbol){
        grid[ind-1]=symbol;
        showGrid(grid);
        return grid;
    }

    public static boolean winningCon(char []grid, char symbol){
        if((grid[0]==symbol && grid[1]==symbol && grid[2]==symbol) || (grid[3]==symbol && grid[4]==symbol && grid[5]==symbol) || (grid[0]==symbol && grid[1]==symbol && grid[2]==symbol) || (grid[6]==symbol && grid[7]==symbol && grid[8]==symbol) || (grid[0]==symbol && grid[3]==symbol && grid[6]==symbol) || (grid[1]==symbol && grid[4]==symbol && grid[7]==symbol) || (grid[2]==symbol && grid[5]==symbol && grid[8]==symbol) || (grid[0]==symbol && grid[4]==symbol && grid[8]==symbol) && (grid[2]==symbol && grid[4]==symbol && grid[6]==symbol)){
            return true;
        }
        return false;
    }

    public static int gameResult(char []grid, char symbol_p1,char symbol_p2,char symbol){
        if(winningCon(grid, symbol)==true && symbol_p1==symbol){
            return 1;
        }else if(winningCon(grid, symbol)==true && symbol_p2==symbol){
            return 2;
        }
        return 0;
    }

    public static void main(String[] args) {

        /*******Welcome massage**********/
        System.out.println("\n\t\t\t[WELCOME TO ZERO KATA GAME]\n\n");

        Scanner sc = new Scanner(System.in);

        /*******Select the sysmbol**********/
        System.out.print("PLAYER 1 select the sysmbol (x/o) : ");
        char symbol_p1 = sc.next().charAt(0);
        char symbol_p2 ;
        
        /*******Sysmbol selection**********/
        if(symbol_p1=='x'){
            symbol_p2='o';
        }else{
            symbol_p2='x';
        }
        
        /*******Grid**********/
        char grid[] = {'1','2','3','4','5','6','7','8','9'};
        showGrid(grid);

        int count=1;

        while (grid.length>=count) {
            System.out.print("PLAYER 1 enter index : ");
            int ind_P1 = sc.nextInt();
            changedGrid(grid, ind_P1, symbol_p1);
            if(gameResult(grid, symbol_p1, symbol_p2, symbol_p1)==1){
                System.out.println("PLAYER 1 won the match.");
                break;
            }
            count++;
            
            if(count==9){ break;}
            System.out.print("PLAYER 2 enter index : ");
            int ind_P2 = sc.nextInt();
            changedGrid(grid, ind_P2, symbol_p2);
            if(gameResult(grid, symbol_p1, symbol_p2, symbol_p2)==2){
                System.out.println("PLAYER 2 won the match.");
                break;
            }
            count++;
        }
        if(count>=9){
            System.out.println("Game over!");
        }
        System.out.println("Thank for playing!");
        sc.close();

    }
}