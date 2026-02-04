package SudokuSolver;

public class SudokuSolver {

  private int[][] grid = new int[][]{
      new int[]{8, 0, 0, 0, 0, 5, 0, 0, 0},
      new int[]{0, 7, 0, 9, 0, 0, 0, 4, 0},
      new int[]{0, 0, 9, 0, 7, 8, 3, 2, 5},
      new int[]{3, 0, 1, 0, 9, 0, 0, 5, 0},
      new int[]{0, 0, 6, 0, 0, 0, 1, 0, 0},
      new int[]{0, 9, 0, 0, 3, 0, 6, 0, 2},
      new int[]{2, 8, 3, 6, 5, 0, 7, 0, 0},
      new int[]{0, 1, 0, 0, 0, 2, 0, 8, 0},
      new int[]{0, 0, 0, 1, 0, 0, 0, 0, 9}
  };

  private boolean valid(int row, int col, int n) {
    for (int i = 0; i < 9; i++) {
      if (grid[row][i] == n) return false;
    }

    for (int i = 0; i < 9; i++) {
      if (grid[i][col] == n) return false;
    }

    int baseRow = (row / 3) * 3;
    int baseCol = (col / 3) * 3;
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        if (grid[baseRow+i][baseCol+j] == n) return false;
      }
    }

    return true;
  }

  private void printGrid() {
    StringBuilder sb = new StringBuilder(500);
    for (int row = 0; row < 9; row++) {
      for (int col = 0; col < 9; col++) {
        sb.append(grid[row][col]);
        sb.append(' ');
      }
      sb.setLength(sb.length() - 1);
      sb.append('\n');
    }
    sb.setLength(sb.length() - 1);
    System.out.println(sb);
  }

  private void solve() {
    for (int row = 0; row < 9; row++) {
      for (int col = 0; col < 9; col++) {
        if (grid[row][col] == 0) {
          for (int n = 1; n < 10; n++) {
            if (valid(row, col, n)) {
              grid[row][col] = n;
              solve();
              grid[row][col] = 0;
            }
          }
          return;
        }
      }
    }

    printGrid();
  }

  public static void main(String[] args) {
    SudokuSolver s = new SudokuSolver();
    s.solve();
  }

}
