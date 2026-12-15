package basisdata;

import java.sql.SQLException;
import java.util.List;
import model.AlatMusik;

public interface AlatMusikDAO {

    void simpan(AlatMusik alat) throws SQLException;

    AlatMusik cariKode(String kodeAlat) throws SQLException;

    List<AlatMusik> ambilSemua() throws SQLException;

    void perbaruiStatus(String kodeAlat, String statusBaru) throws SQLException;

    void hapus(String kodeAlat) throws SQLException;
}