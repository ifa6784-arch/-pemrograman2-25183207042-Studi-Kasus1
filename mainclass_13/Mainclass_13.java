package mainclass_13;
public class Mainclass_13 {                             
    static String rupiah(double nilai) {                
        String angka = String.valueOf((long) nilai);    
        String hasil = "";                              
        int hitung = 0;                               
        
        for (int i = angka.length() - 1; i >= 0; i--) { 
            hasil = angka.charAt(i) + hasil;            
            hitung++;                                   
            if (hitung % 3 == 0 && i != 0) {            
                hasil = "." + hasil;                    
            }
        }
        return "Rp" + hasil;                            
    }

    public static void main(String[] args) {            
        Kendaraan[] daftar = new Kendaraan[2];          
        int[] lama = {2, 3};                            

        daftar[0] = new Mobil("N 1234 AB", "Avanza", 350000, true); 
        daftar[1] = new Motor("N 5678 CD", "Vario", 80000);         

        System.out.println("=== Info Kendaraan ===");   
        for (int i = 0; i < daftar.length; i++) {       
            daftar[i].tampilkanInfo();                  
        }

        System.out.println("=== Biaya Sewa ===");    
        double total = 0;                               
        for (int i = 0; i < daftar.length; i++) {       
            double biaya = daftar[i].hitungBiayaSewa(lama[i]); 
            total += biaya;                           
            System.out.println(daftar[i].getClass().getSimpleName() + " " + daftar[i].getMerk() 
                    + " (" + daftar[i].getPlatNomor() + ") - " + lama[i]                        
                    + " hari : " + rupiah(biaya));                                              
        }

        System.out.println("Total biaya sewa : " + rupiah(total)); 
    }
}                                                      
