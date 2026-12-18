
package mainclass_13;
public abstract class Kendaraan {
    private String platNomor;
    private String merk;
    private double tarifPerHari;

    public Kendaraan(String platNomor, String merk, double tarifPerHari) { 
        this.platNomor = platNomor;
        this.merk = merk; 
        this.tarifPerHari = tarifPerHari;
    }
    public String getPlatNomor() { 
        return platNomor;
    }
    public String getMerk() {
        return merk;
    }
    public double getTarifPerHari() {
        return tarifPerHari;
    }
    public void tampilkanInfo() {
        System.out.println(getClass().getSimpleName() + " " + merk 
                + " (" + platNomor + ") -> tarif Rp" + (long) tarifPerHari + "/hari"); 
    }
    public abstract double hitungBiayaSewa(int hari);   
}