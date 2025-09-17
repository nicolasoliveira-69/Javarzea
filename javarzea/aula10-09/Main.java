import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       double[][] arrayBi = new double[3][3];
       Scanner s = new Scanner(System.in);
    
       for(int i = 0; i < arrayBi.length; i++)
          for(int j = 0; i < arrayBi[i].length;j++) {
            System.out.println("Informe o valor da posição ["+i+"]["+j+"]:");
            arrayBi[i][j] = Double.parseDouble(s.nextLine());
          }
          imprimiArrayBi(arrayBi);
    }

    public static void imprimiArrayBi(double[][] array) {
        for(int i = 0; i < array.length; i++) {
           for(int j = 0; j < array[i].length; j++ )
           System.out.println(array[i][j]); 
        }
    }
}
