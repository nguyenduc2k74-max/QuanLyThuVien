interface IThanhtien {
    double tinhThanhTien();
}

abstract class Sach implements IThanhtien {
    protected String maSach;
    protected String tenSach;
    protected double donGia;
    protected int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public abstract void hienThiThongTin();
}

class SachGiaoKhoa extends Sach {
    private String tinhTrang; 

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if ("cu".equalsIgnoreCase(tinhTrang)) {
            return soLuong * donGia * 0.5;
        }
        return soLuong * donGia;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("SGK | Ma: " + maSach
                + " | Ten: " + tenSach
                + " | So luong: " + soLuong
                + " | Don gia: " + donGia
                + " | Tinh trang: " + tinhTrang
                + " | Thanh tien: " + tinhThanhTien());
    }
}

class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong, double thue) {
        super(maSach, tenSach, donGia, soLuong);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("STK | Ma: " + maSach
                + " | Ten: " + tenSach
                + " | So luong: " + soLuong
                + " | Don gia: " + donGia
                + " | Thue: " + thue
                + " | Thanh tien: " + tinhThanhTien());
    }
}

class QuanLySach {
    public static void main(String[] args) {
        Sach[] dsSach = new Sach[3];
        dsSach[0] = new SachGiaoKhoa("SGK01", "Lap trinh Java", 50000, 3, "moi");
        dsSach[1] = new SachGiaoKhoa("SGK02", "Co so du lieu", 40000, 2, "cu");
        dsSach[2] = new SachThamKhao("STK01", "Thiet ke he thong", 120000, 1, 10000);

        double tongTien = 0;
        for (Sach sach : dsSach) {
            sach.hienThiThongTin();
            tongTien += sach.tinhThanhTien();
        }

        System.out.println("Tong thanh tien: " + tongTien);
    }
}
