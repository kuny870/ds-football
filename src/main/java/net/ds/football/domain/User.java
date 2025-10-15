//package net.ds.football.domain;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.EnumType;
//import jakarta.persistence.Enumerated;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//import lombok.AccessLevel;
//import lombok.Builder;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import net.ds.football.common.enums.UserDvType;
//import net.ds.football.model.form.UserForm;
//import org.hibernate.annotations.DynamicUpdate;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//@DynamicUpdate
//@Getter
//@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@Table(name = "tbl_user")
//@Entity
//public class User {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "user_pid")
//    private Long id;
//    @Column(name = "user_dv_ty")
//    @Enumerated(EnumType.STRING)
//    private UserDvType userDvTy;
//    @Column(name = "user_id")
//    private String userId;
//    @Column(name = "user_password")
//    private String userPassword;
//    @Column(name = "user_nm")
//    private String userNm;
//    @Column(name = "use_st_ymd")
//    private LocalDate useStYmd;
//    @Column(name = "use_end_ymd")
//    private LocalDate useEndYmd;
//    @Column(name = "tmp_password_at", columnDefinition = "char")
//    private String tmpPasswordAt;
//    @Column(name = "password_updde_city")
//    private LocalDateTime passwordUpddeCity;
//    @Column(name = "ctpn")
//    private String ctpn;
//    @Column(name = "email")
//    private String email;
//    @Column(name = "rmk")
//    private String rmk;
//    @Column(name = "reg_ps_id")
//    private String regPsId;
//    @Column(name = "reg_dtm")
//    private LocalDateTime regDtm;
//    @Column(name = "upd_ps_id")
//    private String updPsId;
//    @Column(name = "upd_dtm")
//    private LocalDateTime updDtm;
//    @Column(name = "del_at", columnDefinition = "char")
//    private String delAt;
//    @Column(name = "use_at", columnDefinition = "char")
//    private String useAt;
//
//    @Builder
//    public User(Long id, UserDvType userDvTy, String userId, String userPassword, String userNm, LocalDate useStYmd, LocalDate useEndYmd, String tmpPasswordAt, LocalDateTime passwordUpddeCity, String ctpn, String email, String rmk, String regPsId, LocalDateTime regDtm, String updPsId, LocalDateTime updDtm, String delAt, String useAt) {
//        this.id = id;
//        this.userDvTy = userDvTy;
//        this.userId = userId;
//        this.userPassword = userPassword;
//        this.userNm = userNm;
//        this.useStYmd = useStYmd;
//        this.useEndYmd = useEndYmd;
//        this.tmpPasswordAt = tmpPasswordAt;
//        this.passwordUpddeCity = passwordUpddeCity;
//        this.ctpn = ctpn;
//        this.email = email;
//        this.rmk = rmk;
//        this.regPsId = regPsId;
//        this.regDtm = regDtm;
//        this.updPsId = updPsId;
//        this.updDtm = updDtm;
//        this.delAt = delAt;
//        this.useAt = useAt;
//    }
//
//    public void modify(UserForm.ModifyFrom form, String updPsId) {
//        this.userNm = form.getUserNm();
//        this.ctpn = form.getCtpn();
//        this.email = form.getEmail();
//        this.updPsId = updPsId;
//        this.updDtm = LocalDateTime.now();
//    }
//
//    public void changePwd(String encPwd, String updPsId) {
//        this.userPassword = encPwd;
//        this.tmpPasswordAt = "N";
//        this.passwordUpddeCity = LocalDateTime.now();
//        this.updPsId = updPsId;
//        this.updDtm = LocalDateTime.now();
//    }
//
//    public void resetPwd(String tmpPwd, String updPsId) {
//        this.userPassword = tmpPwd;
//        this.tmpPasswordAt = "Y";
//        this.passwordUpddeCity = LocalDateTime.now();
//        this.updPsId = updPsId;
//        this.updDtm = LocalDateTime.now();
//    }
//
//}
