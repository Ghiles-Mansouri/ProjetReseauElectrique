package application;
/** La classe main sert de point d'entrée pour le programme
 * * Son rôle unique est d'initialiser le programme en créant une instance de la classe Programme et en lui transmettant les arguments de la ligne de commande.
 */
public class Main {
	/**
     * Méthode principale standard de Java
     * @param args Tableau des arguments de la ligne de commande pour déterminer le mode d'exécution (Mode Fichier ou Mode Manuel).
     */
    public static void main(String[] args){
        new Programme().start(args);// Instancie le programme et lance la logique de contrôle en lui passant les paramètres du terminal.
    }
}
