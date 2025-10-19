package ThiThu.entity;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class BaiHat {
    private int id;
    private String tenBaiHat;
    private String tenTacGia;
    private int thoiLuong;
    private Date ngaySanXuat;
    private double gia;
    private int caSiId;
    private boolean phatHanhDia;
    private Date ngayRaMat;
}
