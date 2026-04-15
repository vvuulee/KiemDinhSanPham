public class KiemTraSo {
    public static void main(String[] args) {
        // Khai báo một mảng các số nguyên
        int[] danhSachSo = {10, 15, 22, 37, 40, 53};

        System.out.println("Bắt đầu kiểm tra danh sách số:");
        
        // Gọi phương thức xử lý
        phanLoaiSo(danhSachSo);
    }

    /**
     * Phương thức sử dụng vòng lặp để duyệt mảng 
     * và lệnh rẽ nhánh để kiểm tra điều kiện
     */
    public static void phanLoaiSo(int[] mang) {
        // 1. Vòng lặp (for-each) để duyệt qua từng phần tử trong mảng
        for (int so : mang) {
            
            // 2. Lệnh rẽ nhánh (if-else) để kiểm tra số chẵn hay lẻ
            if (so % 2 == 0) {
                System.out.println("Số " + so + " là: Số chẵn");
            } else {
                System.out.println("Số " + so + " là: Số lẻ");
            }
            
        }
    }
}