import java.util.Scanner;
public class Zadatak1 {
    public static void main(String[] args){
        Scanner unos = new Scanner(System.in);
        String recenica = unos.nextLine();


        int brojSlova = 0;
        int brojBrojeva = 0;
        int brojOstalo= 0;

        for(int i = 0 ; i < recenica.length() ; i++){

            if(Character.isLetter(recenica.charAt(i))){
                brojSlova = brojSlova + 1;
            } else if (Character.isDigit(recenica.charAt(i))) {
                brojBrojeva = brojBrojeva + 1;
            } else {
                brojOstalo = brojOstalo + 1 ;
            }
        }
        System.out.println("Slova : " + brojSlova  );
        System.out.println("Brojevi : " + brojBrojeva  );
        System.out.println("Ostali znakovi : " + brojOstalo);


    }
}
