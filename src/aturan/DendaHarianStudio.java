package aturan;

public class DendaHarianStudio implements AturanDendaMusik {

    private final long tarifPerHari;

    public DendaHarianStudio(long tarifPerHari) {
        this.tarifPerHari = Math.max(0L, tarifPerHari);
    }

    @Override
    public long hitungDenda(long hariTerlambat) {
        if (hariTerlambat <= 0) {
            return 0L;
        }
        return hariTerlambat * tarifPerHari;
    }
}