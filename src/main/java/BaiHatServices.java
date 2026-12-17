import java.util.ArrayList;
import java.util.List;

public class BaiHatServices {
    private List<BaiHat> list = new ArrayList<>();
    public void validate(BaiHat bh){
        if(bh == null){
            throw  new IllegalArgumentException("ko dc de trong");
        }
        if(bh.getMa() == null || bh.getMa().trim().isEmpty()){
            throw  new IllegalArgumentException("ten bai hat ko dc trong");
        }
        if(bh.getTen() == null || bh.getTen().trim().isEmpty()){
            throw  new IllegalArgumentException("ten bai hat ko dc trong");
        }
        if(bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty()){
            throw  new IllegalArgumentException("ten bai hat ko dc trong");
        }
        if(bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()){
            throw  new IllegalArgumentException("ten bai hat ko dc trong");
        }
        if(bh.getThoiLuong() < 2.00f || bh.getThoiLuong() > 5.59f){
            throw new IllegalArgumentException("thoi luong phai tu 2p - 5:59p");
        }
    }
    public boolean themBaiHat(BaiHat bh){
        validate(bh);
        for(BaiHat s : list){
            if(s.getMa().equals(bh.getMa())){
                throw new IllegalArgumentException("ma trung");
            }
        }
        list.add(bh);
        return true;
    }
}
