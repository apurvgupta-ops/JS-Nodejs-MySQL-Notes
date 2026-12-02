package javascript;

class Solution {

    // !Patterns questions
    // ? Square pattern
    public void square(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();

        }
    }

    // ?Right angled triangle
    public void rightAngledTriangle(int n) {
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // ?Right angled triangle with incremental counting
    public void rightAngledTriangleCounting(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // ?Right angled triangle with same counting
    public void rightAngledTriangleSameCounting(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    // ?Inverted Right Angled Triangle
    public void InvertedRightAngledTriangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // ?Inverted Right angled triangle with incremental counting
    public void InvertedRightAngledIncrementalTriangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // ?Triangle
    public void triangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n - i; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i * 2 - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // ?Inverted Triangle
    public void invertedTriangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < i; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < (2 * n) - (i * 2 + 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // ?Diamond
    public void diamond(int n) {
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n - i; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i * 2 - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 0; i < n; i++) {
            for (int k = 0; k < i; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < (2 * n) - (i * 2 + 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // ?Side Triangle
    public void sideTriangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();

        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("*");
            }
            System.out.println();

        }
    }

    // ?O1Triangle
    public void zeroOneTriangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print((i + j) % 2);
            }
            System.out.println();
        }
    }

    // ?2 Triangle one is inverted and with counting
    public void rightPlusInvertedTriangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int k = 0; k < 2 * (n - i); k++) {
                System.out.print(" ");
            }
            for (int j = i; j > 0; j--) {
                System.out.print(j);
            }
            System.out.println();

        }
    }

    // ?Right Angled Counting
    public void rightAngledCounting(int n) {
        int num = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(num);
                num++;
            }
            System.out.println();

        }
    }

    // ?Right Triangle Albhabet
    public void rightTriangleAlbhabet(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print((char) ('A' + j) + " ");
            }
            System.out.println();
        }
    }

    // ?inverted Right Triangle Albhabet
    public void InvertedRightTriangleAlbhabet(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print((char) ('A' + j) + " ");
            }
            System.out.println();
        }
    }

    // ?inverted Right Triangle Same Albhabet
    public void InvertedRightTriangleSameAlbhabet(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print((char) ('A' + i) + " ");
            }
            System.out.println();
        }
    }

    // ?Triangle with Alphabet
    public void triangleWithAlphabet(int n) {
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n - i; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print((char) ('A' + j));
                // System.out.print("*");
            }
            for (int j = i - 1; j > 0; j--) {
                System.out.print((char) ('A' + j - 1));
            }

            System.out.println();
        }
    }

    // ?Inverted Reverse Alphabet
    public void reverseAlphabet(int n) {
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print((char) ('A' + (n - i) + j));
            }
            System.out.println();
        }
    }

    // ?Hollow Diamond
    public void hollowDiamond(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("*");
            }

            // space
            for (int k = 0; k < (i * 2) + 1; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < n - i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            // space
            for (int k = 0; k < 2 * n - (i * 2 + 1); k++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // ?Butterfly Pattern
    public void butterflyPattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            // space
            for (int k = 0; k < 2 * n - (i * 2); k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("*");
            }
            // space
            for (int k = 0; k < (i * 2); k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < n - i; j++) {
                System.out.print("*");
            }
            System.out.println();

        }
    }

    // ?Hollow Rectangle
    public void hollowRectangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || i == n - 1 || j == 0 || j == n - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    // ?square pattern with incremental counting
    public void squareIncrementalCounting(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < (n * 2) - 1; j++) {
                System.out.print();
            }
            System.out.println();
        }
    }

}

public class revision {

    public static void main(String[] args) {
        int n = 5;
        Solution solver = new Solution();

        System.out.println("Square Pattern");
        solver.square(n);

        System.out.println("\nRight Angled Triangle");
        solver.rightAngledTriangle(n);

        System.out.println("\nRight Angled Triangle with incremental counting");
        solver.rightAngledTriangleCounting(n);

        System.out.println("\nRight Angled Triangle with same counting");
        solver.rightAngledTriangleSameCounting(n);

        System.out.println("\nInverted Right Angled Triangle");
        solver.InvertedRightAngledTriangle(n);

        System.out.println("\nInverted Right Angled Triangle with incremental counting");
        solver.InvertedRightAngledIncrementalTriangle(n);

        System.out.println("\nTriangle");
        solver.triangle(n);

        System.out.println("\nInverted Triangle");
        solver.invertedTriangle(n);

        System.out.println("\nDiamond");
        solver.diamond(n);

        System.out.println("\nSide Triangle");
        solver.sideTriangle(n);

        System.out.println("\nZero One Triangle");
        solver.zeroOneTriangle(n);

        System.out.println("\nTriangle one is inverted and with counting");
        solver.rightPlusInvertedTriangle(n);

        System.out.println("\nRight Angled Counting");
        solver.rightAngledCounting(n);

        System.out.println("\nRight Triangle Albhabet");
        solver.rightTriangleAlbhabet(n);

        System.out.println("\nInverted Right Triangle Albhabet");
        solver.InvertedRightTriangleAlbhabet(n);

        System.out.println("\nInverted Right Triangle Same Albhabet");
        solver.InvertedRightTriangleSameAlbhabet(n);

        System.out.println("\nTriangle with Alphabet");
        solver.triangleWithAlphabet(n);

        System.out.println("\nInverted Reverse Alphabet");
        solver.reverseAlphabet(n);

        System.out.println("\nHollow Diamond");
        solver.hollowDiamond(n);

        System.out.println("\nButterfly pattern");
        solver.butterflyPattern(n);

        System.out.println("\nHollow rectangle pattern");
        solver.hollowRectangle(n);

        System.out.println("\nHollow rectangle pattern");
        solver.hollowRectangle(n);

        System.out.println("\nSquare pattern with incremental counting");
        solver.squareIncrementalCounting(n);
    }

    public static void main1(String[] args) {
    }

}
