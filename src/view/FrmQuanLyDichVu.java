package view;

import dao.DichVuDAO;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import model.DichVu;
import model.LoaiDichVu;

public class FrmQuanLyDichVu extends JFrame {

    private final DichVuDAO dao = new DichVuDAO();

    private JTextField txtMaDV, txtTenDV, txtDonGia, txtThoiGian, txtTimKiem;
    private JComboBox<LoaiItem> cboLoaiForm, cboLoaiFilter;
    private JTable tblDichVu;
    private DefaultTableModel tableModel;

    public FrmQuanLyDichVu() {
        setTitle("Quản lý dịch vụ - Spa & Tóc (Thành viên 3)");
        setSize(960, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initMenuBar();
        initComponents();
        loadLoaiDichVu();
        loadTable(dao.getAll());
    }

    private void initMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuDieuHuong = new JMenu("Điều hướng");
        JMenuItem itemDichVu = new JMenuItem("Quản lý dịch vụ");
        JMenuItem itemKhachHang = new JMenuItem("Quản lý khách hàng (TV 1)");
        JMenuItem itemNhanVien = new JMenuItem("Quản lý nhân viên (TV 2)");
        JMenuItem itemThoat = new JMenuItem("Thoát");

        itemDichVu.addActionListener(e -> loadTable(dao.getAll()));
        itemKhachHang.addActionListener(e -> JOptionPane.showMessageDialog(this, "Mở FrmQuanLyKhachHang (TV 1) khi nhóm ghép xong."));
        itemNhanVien.addActionListener(e -> JOptionPane.showMessageDialog(this, "Mở FrmQuanLyNhanVien (TV 2) khi nhóm ghép xong."));
        itemThoat.addActionListener(e -> System.exit(0));

        menuDieuHuong.add(itemDichVu);
        menuDieuHuong.add(itemKhachHang);
        menuDieuHuong.add(itemNhanVien);
        menuDieuHuong.addSeparator();
        menuDieuHuong.add(itemThoat);

        menuBar.add(menuDieuHuong);
        setJMenuBar(menuBar);
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        JPanel pnlTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        pnlTop.setBorder(BorderFactory.createTitledBorder("Tìm kiếm & Phân loại dịch vụ"));

        txtTimKiem = new JTextField(22);
        JButton btnTim = new JButton("Tìm kiếm");
        cboLoaiFilter = new JComboBox<>();
        JButton btnTatCa = new JButton("Tất cả");

        pnlTop.add(new JLabel("Tên dịch vụ:"));
        pnlTop.add(txtTimKiem);
        pnlTop.add(btnTim);
        pnlTop.add(new JLabel("Loại dịch vụ:"));
        pnlTop.add(cboLoaiFilter);
        pnlTop.add(btnTatCa);

        add(pnlTop, BorderLayout.NORTH);

        JPanel pnlCenter = new JPanel(new BorderLayout(8, 8));

        JPanel pnlForm = new JPanel(new GridLayout(3, 4, 10, 8));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Thông tin dịch vụ"));

        txtMaDV = new JTextField();
        txtMaDV.setEditable(false);
        txtTenDV = new JTextField();
        txtDonGia = new JTextField();
        txtThoiGian = new JTextField();
        cboLoaiForm = new JComboBox<>();

        pnlForm.add(new JLabel("Mã DV:"));
        pnlForm.add(txtMaDV);
        pnlForm.add(new JLabel("Tên dịch vụ:"));
        pnlForm.add(txtTenDV);

        pnlForm.add(new JLabel("Đơn giá (VNĐ):"));
        pnlForm.add(txtDonGia);
        pnlForm.add(new JLabel("Thời gian (phút):"));
        pnlForm.add(txtThoiGian);

        pnlForm.add(new JLabel("Loại dịch vụ:"));
        pnlForm.add(cboLoaiForm);
        pnlForm.add(new JLabel(""));
        pnlForm.add(new JLabel(""));

        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 6));
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        JButton btnCapNhatGiaTG = new JButton("Cập nhật giá & TG");
        JButton btnLamMoi = new JButton("Làm mới");

        pnlButtons.add(btnThem);
        pnlButtons.add(btnSua);
        pnlButtons.add(btnXoa);
        pnlButtons.add(btnCapNhatGiaTG);
        pnlButtons.add(btnLamMoi);

        pnlCenter.add(pnlForm, BorderLayout.CENTER);
        pnlCenter.add(pnlButtons, BorderLayout.SOUTH);

        add(pnlCenter, BorderLayout.CENTER);

        tableModel = new DefaultTableModel(
                new Object[]{"Mã DV", "Tên dịch vụ", "Đơn giá", "Thời gian (phút)", "Mã loại"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblDichVu = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblDichVu);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách dịch vụ"));
        scrollPane.setPreferredSize(new Dimension(0, 290));

        add(scrollPane, BorderLayout.SOUTH);

        tblDichVu.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromSelectedRow();
            }
        });

        btnTim.addActionListener(e -> loadTable(dao.searchByName(txtTimKiem.getText())));
        btnTatCa.addActionListener(e -> {
            txtTimKiem.setText("");
            if (cboLoaiFilter.getItemCount() > 0) {
                cboLoaiFilter.setSelectedIndex(0);
            }
            loadTable(dao.getAll());
        });

        cboLoaiFilter.addActionListener(e -> {
            LoaiItem selected = (LoaiItem) cboLoaiFilter.getSelectedItem();
            if (selected == null || "ALL".equals(selected.getMaLoai())) {
                loadTable(dao.getAll());
            } else {
                loadTable(dao.filterByLoai(selected.getMaLoai()));
            }
        });

        btnThem.addActionListener(e -> handleInsert());
        btnSua.addActionListener(e -> handleUpdate());
        btnXoa.addActionListener(e -> handleDelete());
        btnCapNhatGiaTG.addActionListener(e -> handleUpdateGiaThoiGian());
        btnLamMoi.addActionListener(e -> clearForm());
    }

    private void loadLoaiDichVu() {
        cboLoaiForm.removeAllItems();
        cboLoaiFilter.removeAllItems();
        cboLoaiFilter.addItem(new LoaiItem("ALL", "-- Tất cả loại --"));

        List<LoaiDichVu> list = dao.getAllLoaiDichVu();
        for (LoaiDichVu loai : list) {
            LoaiItem item = new LoaiItem(loai.getMaLoai(), loai.getTenLoai());
            cboLoaiForm.addItem(item);
            cboLoaiFilter.addItem(item);
        }
    }

    private void loadTable(List<DichVu> list) {
        tableModel.setRowCount(0);
        for (DichVu dv : list) {
            tableModel.addRow(new Object[]{
                    dv.getMaDV(),
                    dv.getTenDV(),
                    dv.getDonGia(),
                    dv.getThoiGian(),
                    dv.getMaLoai()
            });
        }
    }

    private void fillFormFromSelectedRow() {
        int row = tblDichVu.getSelectedRow();
        if (row < 0) {
            return;
        }

        txtMaDV.setText(tableModel.getValueAt(row, 0).toString());
        txtTenDV.setText(tableModel.getValueAt(row, 1).toString());
        txtDonGia.setText(tableModel.getValueAt(row, 2).toString());
        txtThoiGian.setText(tableModel.getValueAt(row, 3).toString());

        String maLoai = tableModel.getValueAt(row, 4).toString();
        for (int i = 0; i < cboLoaiForm.getItemCount(); i++) {
            if (cboLoaiForm.getItemAt(i).getMaLoai().equals(maLoai)) {
                cboLoaiForm.setSelectedIndex(i);
                break;
            }
        }
    }

    private void handleInsert() {
        try {
            String ten = txtTenDV.getText().trim();
            double gia = Double.parseDouble(txtDonGia.getText().trim());
            int tg = Integer.parseInt(txtThoiGian.getText().trim());
            LoaiItem loai = (LoaiItem) cboLoaiForm.getSelectedItem();

            if (ten.isEmpty() || loai == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tên và loại dịch vụ.");
                return;
            }

            DichVu dv = new DichVu();
            dv.setTenDV(ten);
            dv.setDonGia(gia);
            dv.setThoiGian(tg);
            dv.setMaLoai(loai.getMaLoai());

            if (dao.insert(dv)) {
                JOptionPane.showMessageDialog(this, "Thêm dịch vụ thành công!");
                loadTable(dao.getAll());
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm thất bại.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Đơn giá và thời gian phải là số hợp lệ.");
        }
    }

    private void handleUpdate() {
        if (txtMaDV.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn dịch vụ cần sửa.");
            return;
        }
        try {
            int maDV = Integer.parseInt(txtMaDV.getText());
            String ten = txtTenDV.getText().trim();
            double gia = Double.parseDouble(txtDonGia.getText().trim());
            int tg = Integer.parseInt(txtThoiGian.getText().trim());
            LoaiItem loai = (LoaiItem) cboLoaiForm.getSelectedItem();

            if (ten.isEmpty() || loai == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tên và loại dịch vụ.");
                return;
            }

            DichVu dv = new DichVu(maDV, ten, gia, tg, loai.getMaLoai());
            if (dao.update(dv)) {
                JOptionPane.showMessageDialog(this, "Cập nhật dịch vụ thành công!");
                loadTable(dao.getAll());
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Đơn giá và thời gian phải là số hợp lệ.");
        }
    }

    private void handleUpdateGiaThoiGian() {
        if (txtMaDV.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn dịch vụ cần cập nhật giá và thời gian.");
            return;
        }
        try {
            int maDV = Integer.parseInt(txtMaDV.getText());
            double gia = Double.parseDouble(txtDonGia.getText().trim());
            int tg = Integer.parseInt(txtThoiGian.getText().trim());

            if (dao.updateGiaVaThoiGian(maDV, gia, tg)) {
                JOptionPane.showMessageDialog(this, "Đã cập nhật giá và thời gian thực hiện!");
                loadTable(dao.getAll());
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Đơn giá và thời gian phải là số hợp lệ.");
        }
    }

    private void handleDelete() {
        if (txtMaDV.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn dịch vụ cần xóa.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Xóa dịch vụ này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int maDV = Integer.parseInt(txtMaDV.getText());
            if (dao.delete(maDV)) {
                JOptionPane.showMessageDialog(this, "Đã xóa dịch vụ.");
                loadTable(dao.getAll());
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Không thể xóa (có thể đang được tham chiếu).");
            }
        }
    }

    private void clearForm() {
        txtMaDV.setText("");
        txtTenDV.setText("");
        txtDonGia.setText("");
        txtThoiGian.setText("");
        if (cboLoaiForm.getItemCount() > 0) {
            cboLoaiForm.setSelectedIndex(0);
        }
        tblDichVu.clearSelection();
    }

    private static class LoaiItem {

        private final String maLoai;
        private final String tenLoai;

        LoaiItem(String maLoai, String tenLoai) {
            this.maLoai = maLoai;
            this.tenLoai = tenLoai;
        }

        public String getMaLoai() {
            return maLoai;
        }

        @Override
        public String toString() {
            return tenLoai + " (" + maLoai + ")";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmQuanLyDichVu().setVisible(true));
    }
}
