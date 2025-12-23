package Exceptions;
public class ArmeeVideException extends Exception {
    @Override
    public String getMessage(){
        return "Armée vide";
    }
}
