import java.util.Scanner;

public class Main {
    private final static Scanner scanner = new Scanner(System.in);

    private final static PetMachine PetMachine = new PetMachine();

    public static void main(String[] args){
        scanner.useDelimiter("\\n");
        var option = -1;

        do{
            System.out.println("===Escolha uma das opções===");
            System.out.println("1 - Dar banho no pet");
            System.out.println("2 - Abastecer a máquina com água");
            System.out.println("3 - Abastecer a máquina com shampoo");
            System.out.println("4 - Verificar água da maquina");
            System.out.println("5 - Verificar shampoo da máquina");
            System.out.println("6 - Verificar se tem pet no banho");
            System.out.println("7 - Colocar pet na máquina");
            System.out.println("8 - Retirar pet da máquina");
            System.out.println("9 - Limpar a maquina");
            System.out.println("0 - Sair");
            option = scanner.nextInt();

            switch (option){
                case 1 -> PetMachine.takeAShower();
                case 2 -> setWater();
                case 3 -> setShampoo();
                case 4 -> verifyWater();
                case 5 -> verifyShampoo();
                case 6 -> checkIfHasPetInMachine();
                case 7 -> setPetInPetMachine();
                case 8 -> PetMachine.removePet();
                case 9 -> PetMachine.wash();
                case 0 -> System.exit(0);
                default -> System.out.println("Opção invalida");
            }

        } while(option !=0);

    }

    private static void setWater(){
        System.out.println("Tentando colocar água na máquina");
        PetMachine.addWater();
    }

    private static void setShampoo(){
        System.out.println("Tentando colocar shampoo na máquina");
        PetMachine.addShampoo();
    }

    private static void verifyWater() {
        var amout = PetMachine.getWater();
        System.out.println("A Máquina está no momento com " + amout + " litro(s) de água");
    }

    private static void verifyShampoo() {
        var amout = PetMachine.getShampoo();
        System.out.println("A Máquina está no momento com " + amout + " litro(s) de shampoo");
    }

    private static void checkIfHasPetInMachine(){
        var hasPet = PetMachine.hasPet();
        System.out.println(hasPet ? "Tem pet na máquina" : "Não tem pet na maquina");
    }

    public static void setPetInPetMachine(){
        var name = "";
        while(name == null || name.isEmpty()){
            System.out.println("Informe o nome do pet");
            name = scanner.next();
        }
        var pet = new Pet(name);
        PetMachine.setPet(pet);
        System.out.println("O pet " + pet.getName() + " foi colocado na máquina");
    }
}