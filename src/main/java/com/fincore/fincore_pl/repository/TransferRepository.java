package com.fincore.fincore_pl.repository;

import com.fincore.fincore_pl.dto.TransferRequest;
import com.fincore.fincore_pl.dto.TransferResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.Types;
import java.util.Map;

@Repository
public class TransferRepository {

    private final SimpleJdbcCall transferJdbcCall;
    private final SimpleJdbcCall batchJdbcCall;

    public TransferRepository(JdbcTemplate jdbcTemplate) {
        this.transferJdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withCatalogName("PKG_TRANSFER_YONETIMI")
                .withProcedureName("SP_TRANSFER_YAP")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new SqlParameter("p_gonderen_id", Types.NUMERIC),
                        new SqlParameter("p_alici_id", Types.NUMERIC),
                        new SqlParameter("p_tutar", Types.NUMERIC),
                        new SqlParameter("p_aciklama", Types.VARCHAR),
                        new SqlOutParameter("p_islem_id", Types.NUMERIC),
                        new SqlOutParameter("p_durum_mesaji", Types.VARCHAR)
                );

        this.batchJdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withCatalogName("PKG_TRANSFER_YONETIMI")
                .withProcedureName("SP_GUNSONU_BATCH_ISLE")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new SqlOutParameter("p_islenen_adet", Types.NUMERIC)
                );
    }

    public TransferResponse transferYap(TransferRequest request) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("p_gonderen_id", request.gonderenId())
                .addValue("p_alici_id", request.aliciId())
                .addValue("p_tutar", request.tutar())
                .addValue("p_aciklama", request.aciklama());

        Map<String, Object> result = transferJdbcCall.execute(params);

        Long islemId = ((BigDecimal) result.get("p_islem_id")).longValue();
        String mesaj = (String) result.get("p_durum_mesaji");

        return new TransferResponse(islemId, mesaj, true);
    }

    public int gunSonuBatchCalistir() {
        Map<String, Object> result = batchJdbcCall.execute(new MapSqlParameterSource());
        return ((BigDecimal) result.get("p_islenen_adet")).intValue();
    }
}