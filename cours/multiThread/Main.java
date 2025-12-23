public class Main {
    public static void main(String args[]) {
        myThread thread1 = new myThread("Dupond");
        thread1.start();  // quand on le start, execute la methode run 
        myThread thread2 = new myThread("Durant");
        thread2.start();  // quand on le start, execute la methode run 
        
        thread1.interrupt(); // affiche 2 le nom fois sans cette instruction
    }

}
