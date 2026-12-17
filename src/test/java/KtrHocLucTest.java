import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KtrHocLucTest {
    private KtrHocLuc ktr;
    @BeforeEach
    void setup(){
        ktr = new KtrHocLuc();
    }
    //HL 9, 7, 5, 0
    //KHL 11, -1
    @Test
    public void HL_diem9(){
        assertEquals("xuat sac", ktr.ktrHL(9));
    }
    @Test
    public void HL_diem7(){
        assertEquals("gioi", ktr.ktrHL(7));
    }
    @Test
    public void HL_diem5(){
        assertEquals("trung binh", ktr.ktrHL(5));
    }
    @Test
    public void HL_diem0(){
        assertEquals("yeu", ktr.ktrHL(0));
    }
    @Test
    public void KHL_diemam1(){
        assertEquals("diem ph tu 0-10", ktr.ktrHL(-1));
    }
    @Test
    public void KHL_diem11(){
        assertEquals("diem ph tu 0-10", ktr.ktrHL(11));
    }
}