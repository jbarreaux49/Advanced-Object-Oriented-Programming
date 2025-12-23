package src.util;
import java.util.Comparator;
import src.program.Document;


public class TriParRef implements Comparator<Document> {
    // tri les documents par ref de A a Z
    public int compare(Document a, Document b) {
        return a.getRef().compareTo(b.getRef());
    }
}
