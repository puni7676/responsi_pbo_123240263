package controller;

import model.Karyawan;
import view.FrameKaryawan;
        
import javax.swings.JOptionPane;
import javax.swings.table.DefaultTableModel;
import java.util.List;

public class KaryawanController {
    private final Karyawan model;
    private final FrameKaryawan view;
    private List<Karyawan> karyawalist;
    
    public KaryawanController(FrameKaryawan view) {
        this.view = view;
        this.model = new Karyawan;
    }
}
