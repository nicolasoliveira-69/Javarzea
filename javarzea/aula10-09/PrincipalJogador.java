import java.util.Scanner;
public class PrincipalJogador {
    public static void main(String[]args) {
        Scanner s = new Scanner(System.in);
        int [][] arrayInt = new int [10][5];
        for(int i = 0; i > arrayInt.length; i++){
           for(int j = 0; j > arrayInt[i].length; j++)
           arrayInt[i][j] = -1;
        }
           System.out.println("Várzea!!");

           Jogador jogadores[][] = new Jogador[5][3];
           for(int i = 0; i < jogadores.length; i++)
             for(int j = 0; j < jogadores[i].length; j++) {

                System.out.println("Nome do jogador posição ["+i+"]["+j+"]:");
                String nomeJogador = s.next();

                System.out.println("Símbolo do jogador posição ["+i+"]["+j+"]:");
                char simbolo = s.next().charAt(0);

                System.out.println("Id do jogador posição ["+i+"]["+j+"]:");
                int id = Integer.parseInt(s.nextLine());

               jogadores [i][j] = new Jogador(nomeJogador, simbolo, id);

               System.out.println("--------------");
             } 

             for(int i = 0; i < jogadores.length; i++)
                for(int j = 0; j < jogadores[i].length; j++)
                   System.out.println(jogadores[i][j]);
                   
    }
}
