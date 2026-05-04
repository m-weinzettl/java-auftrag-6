import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean loop = true;

        int jahr_1 = 0;
        int jahr_2 = 0;


        while (loop){
            /* Start Jahr*/
            System.out.println("Geben das start Jahr ein: ");
            if (scanner.hasNextInt()){

                jahr_1 = scanner.nextInt();
            }
            else{
                System.out.println("Bitte nur Zahlen eingeben!");
                scanner.next();
                continue;
            }

            /* End Jahr*/
            System.out.println("Geben das end Jahr ein: ");
            if (scanner.hasNextInt()){

                jahr_2 = scanner.nextInt();
            }
            else{
                System.out.println("Bitte nur Zahlen eingeben!");
                scanner.next();
                continue;
            }

            if (jahr_1 > jahr_2){
                System.out.println("Start Jahr muss kleiner sein als end Jahr!");
            }
            else{
                loop = false;
            }
        }



        for (int i = jahr_1; i <= jahr_2; i++){
            if (i % 4 == 0 && (i % 100 != 0 || i % 400 == 0)){
                System.out.println(i + " ist ein Schaltjahr");
            }
            else{
                System.out.println(i);
            }
        }
    }
}
