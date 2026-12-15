package pembanding;

import java.util.Comparator;
import model.AlatMusik;

public class UrutStatusLaluNamaMusik implements Comparator<AlatMusik> {

    @Override
    public int compare(AlatMusik a, AlatMusik b) {
        int cmpStatus = a.getStatus().compareToIgnoreCase(b.getStatus());
        if (cmpStatus != 0) {
            return cmpStatus;
        }
        return a.getNama().compareToIgnoreCase(b.getNama());
    }
}