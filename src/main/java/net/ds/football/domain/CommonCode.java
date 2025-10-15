//package net.ds.football.domain;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//import lombok.AccessLevel;
//import lombok.Builder;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import net.ds.football.model.form.CommonCodeForm;
//import org.hibernate.annotations.DynamicUpdate;
//
//import java.time.LocalDateTime;
//
//@DynamicUpdate
//@Getter
//@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@Table(name = "tbl_common_code")
//@Entity
//public class CommonCode {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "code_pid")
//    private Long id;
//    @Column(name = "code_sno")
//    private Integer codeSno;
//    @Column(name = "code_nm")
//    private String codeNm;
//    @Column(name = "code_dsc")
//    private String codeDsc;
//    @Column(name = "code_value")
//    private String codeValue;
//    @Column(name = "reg_ps_id")
//    private String regPsId;
//    @Column(name = "reg_dtm")
//    private LocalDateTime regDtm;
//    @Column(name = "upd_ps_id")
//    private String updPsId;
//    @Column(name = "upd_dtm")
//    private LocalDateTime updDtm;
//    @Column(name = "use_at", columnDefinition = "char")
//    private String useAt;
//    @Column(name = "del_at", columnDefinition = "char")
//    private String delAt;
//    @Column(name = "prnt_code_pid")
//    private Long prntCodePid;
//
//    @Builder
//    public CommonCode(Long id, Integer codeSno, String codeNm, String codeDsc, String codeValue, String regPsId, LocalDateTime regDtm, String updPsId, LocalDateTime updDtm, String useAt, String delAt, Long prntCodePid) {
//        this.id = id;
//        this.codeSno = codeSno;
//        this.codeNm = codeNm;
//        this.codeDsc = codeDsc;
//        this.codeValue = codeValue;
//        this.regPsId = regPsId;
//        this.regDtm = regDtm;
//        this.updPsId = updPsId;
//        this.updDtm = updDtm;
//        this.useAt = useAt;
//        this.delAt = delAt;
//        this.prntCodePid = prntCodePid;
//    }
//
//    public void modify(CommonCodeForm form, String updPsId) {
//        this.codeNm = form.getCodeNm();
//        this.codeValue = form.getCodeValue();
//        this.codeSno = form.getCodeSno();
//        this.useAt = form.getUseAt();
//        this.updPsId = updPsId;
//        this.updDtm = LocalDateTime.now();
//    }
//
//    public void delete(String updPsId) {
//        this.useAt = "N";
//        this.delAt = "Y";
//        this.updPsId = updPsId;
//        this.updDtm = LocalDateTime.now();
//    }
//
//}
