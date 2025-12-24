package apprendrejava0212;

public class Vol {
    private int id;
    private String numeroVol;
    private String dateVol;
    private String aeroportDepart;
    private String aeroportArrivee;
    private int retardMinutes;
    private int distanceKm;

    public Vol(int id, String numeroVol, String dateVol, String aeroportDepart, String aeroportArrivee, int retardMinutes, int distanceKm) {
        this.id = id;
        this.numeroVol = numeroVol;
        this.dateVol = dateVol;
        this.aeroportDepart = aeroportDepart;
        this.aeroportArrivee = aeroportArrivee;
        this.retardMinutes = retardMinutes;
        this.distanceKm = distanceKm;
    }

    public String getNumeroVol() { return numeroVol; }
    public String getDateVol() { return dateVol; }
    public String getAeroportDepart() { return aeroportDepart; }
    public String getAeroportArrivee() { return aeroportArrivee; }
    public int getRetardMinutes() { return retardMinutes; }
    public int getDistanceKm() { return distanceKm; }

    public boolean isDelayed() {
        return this.retardMinutes > 0;
    }

    @Override
    public String toString() {
        return "Flight " + numeroVol + " [" + aeroportDepart + " -> " + aeroportArrivee + "] Delay: " + retardMinutes + "min";
    }
}