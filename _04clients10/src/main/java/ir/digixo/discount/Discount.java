package ir.digixo.discount;


import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor

public class Discount {

    private Long id;
    @NonNull
    private String code;
    @NonNull
    private BigDecimal discount;

    private LocalDate expiryDate;
}
