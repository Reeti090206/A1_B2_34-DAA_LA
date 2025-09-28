
public class LCS {

    static class Cell {

        int value;
        char move;

        Cell(int value, char move) {
            this.value = value;
            this.move = move;
        }
    }

    public static void findLCS(String x, String y) {
        int m = x.length();
        int n = y.length();
        Cell[][] table = new Cell[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            table[i][0] = new Cell(0, 'h');
        }
        for (int j = 0; j <= n; j++) {
            table[0][j] = new Cell(0, 'h');
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (x.charAt(i - 1) == y.charAt(j - 1)) {
                    table[i][j] = new Cell(table[i - 1][j - 1].value + 1, 'd');
                } else if (table[i - 1][j].value >= table[i][j - 1].value) {
                    table[i][j] = new Cell(table[i - 1][j].value, 'u');
                } else {
                    table[i][j] = new Cell(table[i][j - 1].value, 'l');
                }
            }
        }

        System.out.println("Cost Matrix (value+dir):");
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                System.out.print(table[i][j].value + "" + table[i][j].move + "\t");
            }
            System.out.println();
        }

        System.out.println("\nLength of LCS = " + table[m][n].value);
        System.out.print("LCS = ");
        printLCS(table, x, m, n);
        System.out.println();
    }

    private static void printLCS(Cell[][] table, String x, int i, int j) {
        if (i == 0 || j == 0) {
            return;
        }
        if (table[i][j].move == 'd') {
            printLCS(table, x, i - 1, j - 1);
            System.out.print(x.charAt(i - 1));
        } else if (table[i][j].move == 'u') {
            printLCS(table, x, i - 1, j);
        } else {
            printLCS(table, x, i, j - 1);
        }
    }

    public static void main(String[] args) {
        String a = "AGCCCTAAGGGCTACCTAGCTT";
        String b = "GACAGCCTACAAGCGTTAGCTTG";
        findLCS(a, b);
    }
}
