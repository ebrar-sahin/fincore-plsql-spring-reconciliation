package com.fincore.fincore_pl.dto;

public record TransferResponse(
        Long islemId,
        String durumMesaji,
        boolean basarili
) {}