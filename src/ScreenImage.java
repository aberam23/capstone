import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

// draws a picture of the detector: one green dot per electron
// over many electrons, fringes appear as vertical stripes
public class ScreenImage {

    public static final int WIDTH = 800;
    public static final int HEIGHT = 400;
    public static final int MARGIN = 20;

    // returns true if the picture was saved, false if the file couldn't be written
    public static boolean save(String filename, LinkedList hits, double half_width) {
        BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // black background
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // walk the linked list, drawing each electron
        g.setColor(new Color(120, 255, 140));
        Node curr = hits.head;
        while (curr != null) {
            int px = MARGIN + (int) ((curr.data.get_y() + half_width) / (2 * half_width) * (WIDTH - 2 * MARGIN));
            int py = MARGIN + (int) (curr.data.get_x() * (HEIGHT - 2 * MARGIN));
            g.fillRect(px, py, 2, 2);
            curr = curr.next;
        }

        // labels
        g.setColor(Color.WHITE);
        g.drawString("Detector screen (" + hits.size + " electrons)", MARGIN, 15);
        g.drawString(String.format("%+.2f mm", -half_width * 1000), MARGIN, HEIGHT - 4);
        g.drawString(String.format("%+.2f mm", half_width * 1000), WIDTH - MARGIN - 60, HEIGHT - 4);

        g.dispose();
        try {
            ImageIO.write(image, "png", new File(filename));
            return true;
        } catch (IOException e) {
            // couldn't write the file (no permission, disk full, ...)
            System.out.println("Could not save " + filename + ": " + e.getMessage());
            return false;
        }
    }
}
