public class Exo4 {
    public static void main(String[] args) {
        scanner scanner = new 
        scanner(System.in);
        System.out.print("Entrez votre nom : ");
        String nom = scanner.nextLine();
        System.out.print("Entrez votre prenom : ");
        String prenom = scanner.nextLine();
        System.out.print("Entrez votre age : ");
        int age = scanner.nextInt();
        System.out.print("Entrez votre taille (en m) : ");
        double taille = scanner.nextDouble();
        System.out.println(" je m'appelle :" + nom + " " + prenom + ", je mesure " + taille + "m" + ", mon âge est " + age + " ans.");
    }
}
