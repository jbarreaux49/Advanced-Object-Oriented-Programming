public class myThread extends Thread{
    private String nom;

    public myThread(String nom){
        this.nom = nom;
    }

    public void run() { // quand on le start, execute la methode run 
        System.out.println(this.nom);
        if (this.isInterrupted()) { // permet de stopper le programme avec .interrupt() dans le main
            return;
        } else {
            System.out.println(this.nom);
        }
        for(int i=1; i<=4; i++)  
        {    
            try 
            {    
                Thread.sleep(1500);    
            }catch(Exception e){System.out.println(e);}    
            System.out.println(i);    
        } 
    }
}