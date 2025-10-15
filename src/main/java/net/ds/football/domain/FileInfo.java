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
//import net.ds.football.common.enums.FileDvType;
//import org.hibernate.annotations.DynamicUpdate;
//
//import java.time.LocalDateTime;
//
//@DynamicUpdate
//@Getter
//@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@Table(name = "tbl_file_info")
//@Entity
//public class FileInfo {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "fl_pid")
//    private Long id;
//    @Column(name = "dv_ty")
//    @Enumerated(EnumType.STRING)
//    private FileDvType dvTy;
//    @Column(name = "fl_nm")
//    private String flNm;
//    @Column(name = "chg_fl_nm")
//    private String chgFlNm;
//    @Column(name = "fl_sz")
//    private Long flSz;
//    @Column(name = "fl_sn")
//    private Integer flSn;
//    @Column(name = "fl_extsn")
//    private String flExtsn;
//    @Column(name = "fl_pth")
//    private String flPth;
//    @Column(name = "reg_dtm")
//    private LocalDateTime regDtm;
//    @Column(name = "data_pid")
//    private Long dataPid;
//    @Column(name = "table_nm")
//    private String tableNm;
//
//    @Builder
//    public FileInfo(Long id, FileDvType dvTy, String flNm, String chgFlNm, Long flSz, Integer flSn, String flExtsn, String flPth, LocalDateTime regDtm, Long dataPid, String tableNm) {
//        this.id = id;
//        this.dvTy = dvTy;
//        this.flNm = flNm;
//        this.chgFlNm = chgFlNm;
//        this.flSz = flSz;
//        this.flSn = flSn;
//        this.flExtsn = flExtsn;
//        this.flPth = flPth;
//        this.regDtm = regDtm;
//        this.dataPid = dataPid;
//        this.tableNm = tableNm;
//    }
//
//}
