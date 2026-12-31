package com.fincore.fincore_pl.controller;

import com.fincore.fincore_pl.dto.TransferRequest;
import com.fincore.fincore_pl.dto.TransferResponse;
import com.fincore.fincore_pl.repository.TransferRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/transfer")
public class TransferController {

    private final TransferRepository transferRepository;

    public TransferController(TransferRepository transferRepository) {
        this.transferRepository = transferRepository;
    }

    @PostMapping
    public ResponseEntity<TransferResponse> transfer(@RequestBody TransferRequest request) {
        try {
            TransferResponse response = transferRepository.transferYap(request);
            return ResponseEntity.ok(response);
        } catch (DataAccessException ex) {
            String hataMesaji = ex.getMostSpecificCause().getMessage();
            return ResponseEntity.badRequest().body(new TransferResponse(null, hataMesaji, false));
        }
    }

    @PostMapping("/batch-gunsonu")
    public ResponseEntity batchCalistir() {
        int adet = transferRepository.gunSonuBatchCalistir();
        return ResponseEntity.ok(Map.of(
                "durum", "TAMAMLANDI",
                "islenenAdet", adet
        ));
    }
}