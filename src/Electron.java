// one electron that has landed on the detector screen
public class Electron {

    // physical constants
    public static final double h = 6.62607015e-34;       // h (J*s)
    public static final double m = 9.1093837015e-31;       // electron mass (kg)
    public static final double J_per_EV = 1.602176634e-19;

    // every electron in the experiment has the same energy
    public static final double energy_eV = 100.0;

    private final int number;    // order it arrived in (1, 2, 3, ...)
    private final double x;      // position along the slit direction (m)
    private final double y;      // position across the slits, where fringes show up (m)

    // constructor
    Electron(){
        number = 0;
        x = 0;
        y = 0;
    }

    //electron object includes number of electron and x,y coordinates of where it hits on the screen.
    Electron(int number, double x, double y){
        this.number = number;
        this.x = x;
        this.y = y;
    }

    // de Broglie wavelength: lambda = h / p,  p = sqrt(2 m E)
    public static double get_wavelength() {
        double energy_J = energy_eV * J_per_EV;
        double momentum = Math.sqrt(2 * m * energy_J);
        return h / momentum;
    }

    // print method
    public void print_electron(){
        System.out.printf("#%d: y = %+.4f mm", number, y * 1000);
    }

    //getters
    public double get_x(){
        return x;
    }

    public double get_y(){
        return y;
    }
}
