import javax.swing.*;
import java.awt.*;

public class FractalTree extends JPanel {

    private final int MAX_DEPTH = 9;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Start the tree from the bottom center
        int startX = getWidth() / 2;
        int startY = getHeight() - 50;

        drawTree(g, startX, startY, -90, MAX_DEPTH);
    }

    private void drawTree(Graphics g, int x1, int y1,
                          double angle, int depth) {

        // Base case: stop the recursion
        if (depth == 0) {
            return;
        }

        // Make branches smaller as depth decreases
        int length = depth * 12;

        // Calculate the ending position
        double radians = Math.toRadians(angle);

        int x2 = x1 + (int)(length * Math.cos(radians));
        int y2 = y1 + (int)(length * Math.sin(radians));

        // Draw the current branch
        g.drawLine(x1, y1, x2, y2);

        // Recursively draw the left branch
        drawTree(g, x2, y2, angle - 20, depth - 1);

        // Recursively draw the right branch
        drawTree(g, x2, y2, angle + 30, depth - 1);
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Recursive Fractal Tree");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 700);
        frame.add(new FractalTree());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}