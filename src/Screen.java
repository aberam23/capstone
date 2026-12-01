import java.util.Random;

// the probability distribution of where an electron lands
// 1) find the pattern's brightness at many evenly spaced points
// 2) add it up into a running total (the CDF)
// 3) divide by the final total so the CDF ends at 1
// 4) to land an electron: pick u between 0 and 1, find where CDF = u
public class Screen {

    private final double spacing;       // distance between points (m)
    private final double[] positions;   // y values (m)
    private final double[] cdf;         // running total of probability, 0 to 1

    Screen(SlitPattern pattern, double half_width, int num_points){
        spacing = 2 * half_width / (num_points - 1);
        positions = new double[num_points];
        cdf = new double[num_points];

        double[] brightness = new double[num_points];
        for (int i = 0; i < num_points; i++) {
            positions[i] = -half_width + i * spacing;
            brightness[i] = pattern.get_intensity(positions[i]);
        }

        // trapezoid rule: each strip adds (average height * width)
        for (int i = 1; i < num_points; i++) {
            cdf[i] = cdf[i - 1] + (brightness[i - 1] + brightness[i]) / 2 * spacing;
        }

        // normalize so total probability = 1
        double total = cdf[num_points - 1];
        for (int i = 0; i < num_points; i++) {
            cdf[i] = cdf[i] / total;
        }
    }

    // returns one random landing position y (m) that follows the pattern
    public double sample(Random rand) {
        double u = rand.nextDouble();

        // binary search for the first index where cdf >= u
        int low = 0;
        int high = cdf.length - 1;
        while (low < high) {
            int mid = (low + high) / 2;
            if (cdf[mid] < u) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        if (low == 0) {
            return positions[0];
        }

        // fill in between the two closest points
        double fraction = (u - cdf[low - 1]) / (cdf[low] - cdf[low - 1]);
        return positions[low - 1] + fraction * spacing;
    }
}
