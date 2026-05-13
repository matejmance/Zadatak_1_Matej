import java.util.Scanner;
public class Zadatak1 {
    public static void main(String[] args){
        Scanner unos = new Scanner(System.in);
        String recenica = unos.nextLine();

        String bezPraznog = recenica.replace(" ","");
        int brojPraznog = recenica.length() - bezPraznog.length();

        int brojSlova = 0;
        int brojBrojeva = 0;
        int brojOstalo= brojPraznog;

        for(int i = 0 ; i < bezPraznog.length() ; i++){
            char znak = bezPraznog.charAt(i);
            boolean slovo = Character.isLetter(znak);
            boolean broj = Character.isDigit(znak);
            if(slovo == true){
                brojSlova = brojSlova + 1;
            } else if (broj == true) {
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
