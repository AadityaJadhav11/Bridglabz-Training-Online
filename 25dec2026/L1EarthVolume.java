// Program 7: Calculate Earth's volume in cubic kilometers and cubic miles
public class L1EarthVolume {
    public static void main(String[] args) {
        // Store the Earth's radius and the distance conversion factor.
        double radiusKm = 6378.0;
        double kilometersPerMile = 1.6;
        double sphereVolumeFactor = 4.0 / 3.0;

        // Convert the radius into miles.
        double radiusMiles = radiusKm / kilometersPerMile;

        // Calculate the volume of Earth using the sphere formula.
        double volumeKm = sphereVolumeFactor * Math.PI * Math.pow(radiusKm, 3.0);
        double volumeMiles =
                sphereVolumeFactor * Math.PI * Math.pow(radiusMiles, 3.0);

        System.out.println("The volume of earth in cubic kilometers is "
                + volumeKm + " and cubic miles is " + volumeMiles);
    }
}
