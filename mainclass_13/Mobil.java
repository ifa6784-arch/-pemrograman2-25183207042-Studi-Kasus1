
package mainclass_13;
public class Mobil extends Kendaraan {                 
    private boolean pakaiSopir;                        
    
    public Mobil(String platNomor, String merk, double tarifPerHari, boolean pakaiSopir) { 
        super(platNomor, merk, tarifPerHari);           
        this.pakaiSopir = pakaiSopir;                   
    }

    @Override                                           
    public double hitungBiayaSewa(int hari) {          
        double biaya = getTarifPerHari() * hari;        
        if (pakaiSopir) {                               
            biaya += 150000 * hari;                     
        }
        return biaya;                                   
    }
}
   
