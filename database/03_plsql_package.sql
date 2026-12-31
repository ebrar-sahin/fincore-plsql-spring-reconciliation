CREATE OR REPLACE TRIGGER SYSTEM.TRG_HESAP_BAKIYE_AUDIT
AFTER UPDATE OF BAKIYE ON HESAPLAR
    FOR EACH ROW
    WHEN (OLD.BAKIYE != NEW.BAKIYE)
BEGIN
INSERT INTO HESAP_BAKIYE_AUDIT (HESAP_ID, ESKI_BAKIYE, YENI_BAKIYE, DEGISIM_YAPAN)
VALUES (:OLD.ID, :OLD.BAKIYE, :NEW.BAKIYE, USER);
END;
/

CREATE OR REPLACE PACKAGE SYSTEM.PKG_TRANSFER_YONETIMI AS
    -- Ozel Hata Kodlari (Musteri/Is Kurallari)
    EX_YETERSIZ_BAKIYE   EXCEPTION;
    EX_HESAP_BULUNAMADI  EXCEPTION;
    EX_HESAP_KAPALI      EXCEPTION;
    EX_GECERSIZ_TUTAR    EXCEPTION;

    PRAGMA EXCEPTION_INIT(EX_YETERSIZ_BAKIYE,  -20001);
    PRAGMA EXCEPTION_INIT(EX_HESAP_BULUNAMADI, -20002);
    PRAGMA EXCEPTION_INIT(EX_HESAP_KAPALI,     -20003);
    PRAGMA EXCEPTION_INIT(EX_GECERSIZ_TUTAR,   -20004);

    -- Komisyon hesaplayan fonksiyon
    FUNCTION FN_KOMISYON_HESAPLA(
        p_musteri_tipi IN VARCHAR2,
        p_tutar        IN NUMBER
    ) RETURN NUMBER;

    -- Atomik para transfer proseduru (Spring Boot burayi cagiracak)
    PROCEDURE SP_TRANSFER_YAP(
        p_gonderen_id  IN  NUMBER,
        p_alici_id     IN  NUMBER,
        p_tutar        IN  NUMBER,
        p_aciklama     IN  VARCHAR2,
        p_islem_id     OUT NUMBER,
        p_durum_mesaji OUT VARCHAR2
    );

    -- Gun sonu bekleyen islemleri BULK COLLECT ile isleyen Batch proseduru
    PROCEDURE SP_GUNSONU_BATCH_ISLE(
        p_islenen_adet OUT NUMBER
    );
END PKG_TRANSFER_YONETIMI;

/