package Lab12.service;

import Lab12.entity.BanhTrungThu;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BanhTrungThuService {
    List<BanhTrungThu> list = new ArrayList<>();

    public BanhTrungThuService(){
        list.add(new BanhTrungThu("BN001", "Bánh nướng", "Thập cẩm", 10, 25000));
        list.add(new BanhTrungThu("BN002", "Bánh dẻo", "Trứng muối", 5, 15000));
        list.add(new BanhTrungThu("BN003", "Bánh nướng", "Đậu xanh", 8, 22000));
        list.add(new BanhTrungThu("BN004", "Bánh dẻo", "Trà xanh", 12, 28000));
        list.add(new BanhTrungThu("BN005", "Bánh nướng", "Thập cẩm", 20, 30000));
    }

    public List<BanhTrungThu>getAll(){
        return list;
    }

    public BanhTrungThu findById(String ma){
        for (BanhTrungThu btt : list){
            if (btt.getMa().equalsIgnoreCase(ma)){
                return btt;
            }
        }
        return null;
    }

    public void add(BanhTrungThu btt){
        list.add(btt);
    }

    public void remove(String ma){
        list.removeIf(btt -> btt.getMa().equalsIgnoreCase(ma));
    }

    public void update(BanhTrungThu btt){
        for(int i = 0; i < list.size(); i++){
            if (list.get(i).getMa().equalsIgnoreCase(btt.getMa())){
                list.set(i,btt);
                return;
            }
        }
    }

    public List<BanhTrungThu> searchByMa(String ma){
        List<BanhTrungThu> tim = new ArrayList<>();
        for (BanhTrungThu btt : list){
            if (btt.getMa().toLowerCase().contains(ma.toLowerCase())){
                tim.add(btt);
            }
        }
        return tim;
    }
}
