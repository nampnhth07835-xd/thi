import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServicesTest {
    private BaiHatServices service;
    @BeforeEach
    void setup(){
        service = new BaiHatServices();
    }
    //HL thoi luong 2.00, 2.01, 5.59, 5.58
    //KHL 1.59, 6.00
    @Test
    public void HL_20(){
        BaiHat bh = new BaiHat("BH1","Bai","nam",2.00f,"pop");
        assertEquals(true, service.themBaiHat(bh));
    }
    @Test
    public void HL_201(){
        BaiHat bh = new BaiHat("BH2","Bai","nam",2.01f,"pop");
        assertEquals(true, service.themBaiHat(bh));
    }
    @Test
    public void HL_59(){
        BaiHat bh = new BaiHat("BH3","Bai","nam",5.59f,"pop");
        assertEquals(true, service.themBaiHat(bh));
    }
    @Test
    public void HL_558(){
        BaiHat bh = new BaiHat("BH4","Bai","nam",5.58f,"pop");
        assertEquals(true, service.themBaiHat(bh));
    }
    @Test
    public void KHL_19(){
        BaiHat bh = new BaiHat("BH5","Bai","nam",1.59f,"pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
    @Test
    public void HL_60(){
        BaiHat bh = new BaiHat("BH6","Bai","nam",6.00f,"pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
    @Test
    public void KHL_matrong(){
        BaiHat bh = new BaiHat("","Bai","nam",6.00f,"pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
}