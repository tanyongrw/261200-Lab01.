public class Main {
    public static void main(String[] args) {
        Turtle joshua = new Turtle();

        int[][][] shapes = {
                {{0, 150}, {-100, 85}, {-135, -50},
                        {-180, -150}, {180, -150}, {135, -50},
                        {100, 85}, {0, 150}},

                // Inner hood
                {{0, 110}, {-73, 60}, {-83, -47},
                        {-45, -113}, {45, -113}, {83, -47},
                        {73, 60}, {0, 110}},

                // Metal mask
                {{-58, 58}, {58, 58}, {69, -35},
                        {36, -89}, {-36, -89}, {-69, -35},
                        {-58, 58}},

                // Left eye
                {{-54, 25}, {-13, 13}, {-18, -2},
                        {-54, 7}, {-54, 25}},

                // Right eye
                {{54, 25}, {13, 13}, {18, -2},
                        {54, 7}, {54, 25}},

                // Nose
                {{0, 15}, {-15, -30}, {15, -30},
                        {0, 15}},

                // Left cheek
                {{-67, -22}, {-36, -38}, {-36, -89}},

                // Right cheek
                {{67, -22}, {36, -38}, {36, -89}},

                // Mouth
                {{-36, -47}, {36, -47}, {36, -72},
                        {-36, -72}, {-36, -47}}
        };

        for (int i = 0; i < shapes.length; i++) {

            if (i < 2) {
                joshua.penColor("green");
            } else if (i == 2) {
                joshua.penColor("silver");
            } else {
                joshua.penColor("black");
            }

            for (int point = 0; point < shapes[i].length; point++) {
                int x = shapes[i][point][0];
                int y = shapes[i][point][1];

                joshua.up();
                joshua.home();

                if (x >= 0) {
                    joshua.forward(x);
                } else {
                    joshua.left(180);
                    joshua.forward(-x);
                    joshua.right(180);
                }

                if (y >= 0) {
                    joshua.left(90);
                    joshua.forward(y);
                    joshua.right(90);
                } else {
                    joshua.right(90);
                    joshua.forward(-y);
                    joshua.left(90);
                }

                // Draw a line to the next point
                if (point < shapes[i].length - 1) {
                    int dx = shapes[i][point + 1][0] - x;
                    int dy = shapes[i][point + 1][1] - y;

                    double angle = Math.toDegrees(
                            Math.atan2(dy, dx)
                    );

                    double distance = Math.sqrt(
                            dx * dx + dy * dy
                    );

                    joshua.left(angle);
                    joshua.down();
                    joshua.forward(distance);
                    joshua.up();
                }
            }
        }

        joshua.penColor("black");

        for (int x = -24; x <= 24; x += 12) {
            joshua.up();
            joshua.home();

            if (x < 0) {
                joshua.left(180);
                joshua.forward(-x);
                joshua.right(180);
            } else {
                joshua.forward(x);
            }

            joshua.right(90);
            joshua.forward(47);
            joshua.down();
            joshua.forward(25);
            joshua.up();
        }

        joshua.penColor("blue");

        for (int side = 0; side < 2; side++) {
            joshua.up();
            joshua.home();

            if (side == 0) {
                joshua.left(180);
                joshua.forward(175);
                joshua.right(180);
            } else {
                joshua.forward(175);
            }

            joshua.left(90);
            joshua.forward(45);

            for (int branch = 0; branch < 6; branch++) {
                joshua.down();
                joshua.forward(25);
                joshua.up();
                joshua.left(180);
                joshua.forward(25);
                joshua.left(240);
            }
        }

        joshua.up();
        joshua.home();
        joshua.forward(210);
        joshua.right(90);
        joshua.forward(170);
        joshua.left(90);
    }
}