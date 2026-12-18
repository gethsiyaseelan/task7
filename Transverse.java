
public class Transverse {
    public static void main(String[] args) {

        int a = 0;
        int b = 2;
        int temp;

        int c[][] = {
            {3, 5, 7},
            {5, 4, 2},
            {8, 2, 4}
        };

        // Transpose
        for(int i=0; i<c.length; i++) {
            for(int j=i+1; j<c[0].length; j++) {
                temp = c[i][j];
                c[i][j] = c[j][i];
                c[j][i] = temp;
            }
        }

        // Reverse each row
        for(int i=0; i<c.length; i++) {
            a = 0;
            b = 2;

            while(a < b) {
                temp = c[i][a];
                c[i][a] = c[i][b];
                c[i][b] = temp;

                a++;
                b--;
            }
        }

        // Print
        for(int i=0; i<c.length; i++) {
            for(int j=0; j<c[0].length; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}
