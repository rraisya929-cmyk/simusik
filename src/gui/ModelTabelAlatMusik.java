package gui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.AlatMusik;

public class ModelTabelAlatMusik extends AbstractTableModel {

    private final String[] kolom = {"Kode", "Nama Alat", "Jenis", "Tahun", "Status", "Siap Pinjam"};
    private List<AlatMusik> data = new ArrayList<>();

    public void setData(List<AlatMusik> dataBaru) {
        this.data = (dataBaru != null) ? new ArrayList<>(dataBaru) : new ArrayList<>();
        fireTableDataChanged();
    }

    public AlatMusik getAt(int rowIndex) {
        if (rowIndex < 0 || rowIndex >= data.size()) {
            return null;
        }
        return data.get(rowIndex);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        AlatMusik a = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> a.getKodeAlat();
            case 1 -> a.getNama();
            case 2 -> a.getJenis();
            case 3 -> a.getTahunPerolehan();
            case 4 -> a.getStatus();
            case 5 -> a.siapDipinjam() ? "Ya" : "Tidak";
            default -> "";
        };
    }
}