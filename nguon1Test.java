import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class nguon1Test {

    // Issue #1: Statement Coverage (Bao phủ các lệnh)
    @Test
    public void testStatementCoverage() {
        int[] mang = {2, 3}; 
        assertDoesNotThrow(() -> nguon1.phanLoaiSo(mang));
    }

    // Issue #2: Path Coverage (Bao phủ các đường đi)
    @Test
    public void testPathCoverage() {
        // Đường đi 1: Mảng rỗng
        assertDoesNotThrow(() -> nguon1.phanLoaiSo(new int[]{}));
        
        // Đường đi 2: Mảng chỉ có số chẵn
        assertDoesNotThrow(() -> nguon1.phanLoaiSo(new int[]{2, 4}));
        
        // Đường đi 3: Mảng chỉ có số lẻ
        assertDoesNotThrow(() -> nguon1.phanLoaiSo(new int[]{1, 5}));
    }
}