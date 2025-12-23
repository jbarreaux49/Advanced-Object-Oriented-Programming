public class leverException {
   public static void main(String[] args) {
       int a = 4;
       try {
           if (a < 4) {
               a++;
           }else{
               throw new monException("valeur égale a " + a);
           }
       } catch (monException e) {
           System.out.println("erreur " + e.getCode());
       }
   } 
}
