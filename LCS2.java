
public class LCS2 {

    static class Cell {

        int value;
        char move;

        Cell(int value, char move) {
            this.value = value;
            this.move = move;
        }
    }

    public static void findLRS(String s) {
        int n = s.length();
        Cell[][] table = new Cell[n + 1][n + 1];

        for (int i = 0; i <= n; i++) {
            table[i][0] = new Cell(0, 'h');
            table[0][i] = new Cell(0, 'h');
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == s.charAt(j - 1) && i != j) {
                    table[i][j] = new Cell(table[i - 1][j - 1].value + 1, 'd');
                } else if (table[i - 1][j].value >= table[i][j - 1].value) {
                    table[i][j] = new Cell(table[i - 1][j].value, 'u');
                } else {
                    table[i][j] = new Cell(table[i][j - 1].value, 'l');
                }
            }
        }

        System.out.println("Cost Matrix :");
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                System.out.print(table[i][j].value + "" + table[i][j].move + "\t");
            }
            System.out.println();
        }

        System.out.println("\nLength of LRS = " + table[n][n].value);
        System.out.print("LRS = ");
        printLRS(table, s, n, n);
        System.out.println();
    }

    private static void printLRS(Cell[][] table, String s, int i, int j) {
        if (i == 0 || j == 0) {
            return;
        }
        if (table[i][j].move == 'd') {
            printLRS(table, s, i - 1, j - 1);
            System.out.print(s.charAt(i - 1));
        } else if (table[i][j].move == 'u') {
            printLRS(table, s, i - 1, j);
        } else {
            printLRS(table, s, i, j - 1);
        }
    }

    public static void main(String[] args) {
        String s = "AABCBDC";
        findLRS(s);
    }
}
