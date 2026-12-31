package com.fincore.fincore_pl.dto;

import java.math.BigDecimal;

public record TransferRequest(
        Long gonderenId,
        Long aliciId,
        BigDecimal tutar,
        String aciklama
) {}