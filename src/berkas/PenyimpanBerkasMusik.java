package berkas;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import model.AlatMusik;

public class PenyimpanBerkasMusik {

    private final String namaBerkas;

    public PenyimpanBerkasMusik(String namaBerkas) {
        this.namaBerkas = namaBerkas;
    }

    public void simpan(List<AlatMusik> daftar) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(namaBerkas))) {
            oos.writeObject(new ArrayList<>(daftar));
        }
    }

    @SuppressWarnings("unchecked")
    public List<AlatMusik> muat() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(namaBerkas))) {
            return (List<AlatMusik>) ois.readObject();
        }
    }
}