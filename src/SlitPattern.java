// far-field pattern of 1 or 2 slits
//   envelope (each slit by itself):  (sin(beta) / beta)^2,   beta  = pi * a * sin(theta) / lambda
//   interference (2 slits only):     cos^2(alpha),           alpha = pi * d * sin(theta) / lambda
// the cos^2 part is the interference: the two slits' waves add before squaring
public class SlitPattern {

    private final int num_slits;   // 1 or 2 slits

    SlitPattern(int num_slits){
        this.num_slits = num_slits;
    }

    // relative brightness |psi|^2 at screen position y (m), not normalized
    public double get_intensity(double y) {
        double lambda = Electron.get_wavelength(); //
        double sin_theta = y / Math.sqrt(y * y + Main.screenDistance * Main.screenDistance);

        // single slit envelope
        double beta = Math.PI * Main.slitWidth * sin_theta / lambda;
        double envelope = 1.0;   // sin(x)/x goes to 1 as x goes to 0
        if (Math.abs(beta) > 1e-12) {
            double sinc = Math.sin(beta) / beta;
            envelope = sinc * sinc;
        }

        //stop here if only one slit
        if (num_slits == 1) {
            return envelope;
        }

        // two slits: multiply by the interference term
        double alpha = Math.PI * Main.slitSeparation * sin_theta / lambda;
        return envelope * Math.cos(alpha) * Math.cos(alpha);
    }

    public String get_name() {
        if (num_slits == 1) {
            return "single slit";
        }
        return "double slit";
    }
}
