package assignment.entity;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
public class MayTinh {
    private int ma;
    private String ten;
    private String boNho;
    private String mauSac;
    private String hang;
    private String mieuTa;
    private double gia;
}
