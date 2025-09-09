import java.util.Scanner;
public class NilaiSiswa {
    public static void main(String[] args) {
  Scanner input = new Scanner (System.in);
  System.out.println("Masukkan jumlah siswa");
  int jumlahSiswa = input.nextInt();
  
  int temp = 0;
  for (int i = 1 ; i <= jumlahSiswa; i++   ) {
    System.out.println(i );
    System.out.println("Masukkan nilai siswa: "+i);
    double nilaiSiswa = input.nextDouble();
    temp +=nilaiSiswa;

  } 
  double totalNilaiSiswa = temp / jumlahSiswa;  
System.out.println("Rata rata siswa kelas: " + totalNilaiSiswa);
    
}
}




