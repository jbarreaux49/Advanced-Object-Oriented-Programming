package Armes;
import Soldats.Unite;

public interface Arme {
    public int porter();
    public int degats();
    public void utiliser(Unite u);
}
