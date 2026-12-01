import java.util.Random;
import java.util.Scanner;

// CSC 112: Capstone Project
// Mandy Abercrombie
//
// Project details:
// Computational electron double-slit experiment.
// Each electron lands at ONE random spot chosen from |psi|^2.
// With enough electrons through two slits, the interference fringes show up.
// Also allows user to conduct one-slit experiment to compare with two-slit results.
// Saves resulting .png of screen to directory.

public class Main {

    public static double slitWidth = 100e-9;
    public static double slitSeparation = 500e-9;   // d = 500 nm
    public static double screenDistance = 1.0;      // L = 1 m
    public static int numPoints = 4001;             // points used to build the CDF


    private static int read_input(Scanner input, int max) {
        // only returns a whole number from min to max
        int min = 1;
        while (true) {
            String line = input.nextLine();
            try {
                int value = Integer.parseInt(line.trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.print("Out of range. Please enter " + min + " to " + max + ": ");   // valid integer, wrong range
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter " + min + " to " + max + ": ");   // not an integer
            }
        }
    }

    private static LinkedList fire_electrons(Screen screen, int num_electrons) {
        LinkedList hits = new LinkedList();
        Random rand = new Random();
        for (int i = 1; i <= num_electrons; i++) {
            double x = rand.nextDouble();      // anywhere along the slit's length
            double y = screen.sample(rand);    // where quantum mechanics says it lands
            hits.add_at_tail(new Electron(i, x, y));
        }
        return hits;
    }

    private static void run_experiment(Scanner input) {
        System.out.print("One slit (1) or two slits (2)?: ");
        int num_slits = read_input(input, 2);

        System.out.print("Number of electrons (1-100000)?: ");
        int num_electrons = read_input(input, 100000);

        double wavelength = Electron.get_wavelength();

        // new pattern class
        SlitPattern pattern = new SlitPattern(num_slits);

        // screen only covers the central bright region: first dark spot at sin(theta) = lambda / a
        double half_width = screenDistance * Math.tan(Math.asin(wavelength / slitWidth));
        Screen screen = new Screen(pattern, half_width, numPoints);

        System.out.printf("%s, electron energy: %.1f eV, wavelength: lambda = %.3f nm%n", pattern.get_name(), Electron.energy_eV, wavelength*1e9);
        if (num_slits == 2) {
            System.out.printf("Fringe spacing: %.3f mm%n", wavelength * screenDistance / slitSeparation * 1000);
        }

        LinkedList hits = fire_electrons(screen, num_electrons);
        hits.print(4);
        hits.sanity_check();

        System.out.printf("Mean y: %+.3f mm (theory: 0)%n", hits.get_mean_y() * 1000);
        System.out.printf("Spread: %.3f mm%n", hits.get_standard_deviation_y() * 1000);

        String filename = "detector_" + num_slits + "s_" + num_electrons + "e.png";
        if (ScreenImage.save(filename, hits, half_width)) {
            System.out.println("Saved picture to " + filename);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("---------------------------------------------------------------------");
        System.out.println("THE ELECTRON DOUBLE-SLIT EXPERIMENT");
        System.out.println("By Mandy Abercrombie");
        System.out.println();
        System.out.println("The electron double-slit experiment was fundamental for the foundation of Quantum Mechanics.\n" +
                "In the experiment, electrons are sent through two small slits, then land on a screen to observe the pattern.\n" +
                "Surprisingly, the two separate slits caused the electrons to create a diffraction pattern on the screen,\n" +
                "proving that particles can dually act as waves.\n" +
                "This project is a computational and numerical replication of the results of the experiment.");
        System.out.println("---------------------------------------------------------------------");
        System.out.println();
        System.out.printf("Energy: %.0f eV   Slit separation: %.0f nm%n%n", Electron.energy_eV, slitSeparation * 1e9);

        boolean done = false;
        while (!done) {
            run_experiment(input);
            System.out.print("\nRun again? Yes (1) or No (2): ");
            int choice = read_input(input, 2);
            if (choice == 2) {
                // exits while loop
                done = true;
            }
            System.out.println();
        }
        System.out.println("Goodbye!");
    }
}
