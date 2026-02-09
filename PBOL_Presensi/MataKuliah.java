import java.util.*;

public class MataKuliah {
    private String namaMataKuliah;
    private Dosen dosenPengampu;

    public MataKuliah(String namaMataKuliah, Dosen dosenPengampu) {
        this.namaMataKuliah = namaMataKuliah;
        this.dosenPengampu = dosenPengampu;
    }

    public String getNamaMataKuliah() {
        return namaMataKuliah;
    }

    public void setNamaMataKuliah(String namaMataKuliah) {
        this.namaMataKuliah = namaMataKuliah;
    }

    public Dosen getDosenPengampu() {
        return dosenPengampu;
    }

    public void setDosenPengampu(Dosen dosenPengampu) {
        this.dosenPengampu = dosenPengampu;
    }

    @Override
    public String toString() {
        // Saat ditampilkan di JComboBox, yang terlihat adalah nama MK
        return namaMataKuliah;
    }

    public static List<MataKuliah> dataDummy() {
        List<MataKuliah> list = new ArrayList<>();
        list.add(new MataKuliah("PBOL", new Dosen("Dr. Alb Agung Hadhiatma", "001")));
        list.add(new MataKuliah("Aljabar Linear", new Dosen("Eko Hari Parmadi", "002")));
        list.add(new MataKuliah("SDNL", new Dosen("J.B Wawan, Msc", "003")));
        return list;
    }
}
