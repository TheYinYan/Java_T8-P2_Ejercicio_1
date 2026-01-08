public class App {
    public static void main(String[] args) throws Exception {
        int[][] num = new int[3][6];
        num[0][1] = 30;
        num[0][2] = 2;
        num[0][5] = 5;
        num[1][0] = 75;
        num[2][2] = -2;
        num[2][3] = 9;
        num[2][5] = 11;

        for (int i = -1; i < 3; i++) {
            for (int j = -1; j < 6; j++) {
                System.out.printf("%10+s ",(i == -1 && j != -1)?"Columna "+(j)+" ":(i!=-1 && j==-1)?"Fila "+(i):(i!=-1&&j!=-1)?num[i][j]+" ":" ");
            }
            System.out.println();
        }
    }
}
