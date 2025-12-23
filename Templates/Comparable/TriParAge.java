package Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class TriParAge implements Comparator<classATrier> {
    public TriParAge() {
    }

    // Tri du plus petit age au plus grand
    public int compare(classATrier A, classATrier B) {
        return (int) A.getAge() - B.getAge();
    }

    // Tri plus complexe
    // public int compare(Region a, Region b) {
    // double densiteA = a.getPOP() / a.getSuperficie();
    // double densiteB = b.getPOP() / b.getSuperficie();
    // int result = (int) (densiteA - densiteB);
    // return result;
    // }

    // import java.util.ArrayList;
    // import java.util.Collections;
    public static void main(String[] args) {
        ArrayList<classATrier> A = new ArrayList<classATrier>();
        Collections.sort(A,new TriParAge());
    }
}
