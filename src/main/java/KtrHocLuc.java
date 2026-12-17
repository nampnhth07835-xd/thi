public class KtrHocLuc {
    public String ktrHL(double diem){
        if(diem < 0 || diem > 10){
            throw new IllegalArgumentException("diem ph tu 0-10");
        }
        if(diem >= 9.0){
            return "xuat sac";
        }else if(diem >= 7.0){
            return "gioi";
        }else if(diem >= 5.0){
            return "trung binh";
        }else{
            return "yeu";
        }
    }
}
