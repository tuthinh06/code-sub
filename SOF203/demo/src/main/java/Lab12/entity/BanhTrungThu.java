package Lab12.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BanhTrungThu {
    private String ma;
    private String loaiBanh;
    private String nhanBanh;
    private int soLuong;
    private int giaTien;

}
