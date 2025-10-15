package net.ds.football.model.form;

import lombok.Getter;
import lombok.Setter;
import net.ds.football.common.enums.FileDvType;

import java.time.LocalDateTime;

@Getter
@Setter
public class FileInfoForm {

    private Long flPid;
    private FileDvType dvTy;            // 구분 타입
    private String flNm;		        // 원본파일명(확장자포함)
    private String chgFlNm;		        // 서버파일명(확장자포함)
    private Long flSz;                  // 파일 사이즈
    private Integer flSno;              // 파일 순번
    private String flExtsn;		        // 확장자명(.포함)
    private String flPth;		        // 웹서비스를 위한 루트경로(디렉토리) ex)/upload
    private LocalDateTime regDtHms;     // 등록일
    private Long dataPid;               // 데이터Pid
    private String tableNm;             // 테이블명

}
