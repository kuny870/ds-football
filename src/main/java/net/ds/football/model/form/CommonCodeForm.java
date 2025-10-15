package net.ds.football.model.form;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommonCodeForm {

    private Long id;
    private Integer codeSno;
    private String codeNm;
    private String codeValue;
    private String useAt;
    private Long prntCodePid;

}
