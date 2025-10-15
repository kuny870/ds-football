package net.ds.football.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

public class CommonCodeDto {

    @Getter
    @Setter
    public static class ListDto {
        private Long id;
        private String codeNm;
        private String codeValue;
    }

    @Getter
    @Setter
    public static class TreeDto {
        private Long id;
        @JsonProperty("text")
        private String codeNm;
        private Long prntCodePid;

        private List<TreeDto> items;
    }

    @Getter
    @Setter
    public static class DetailDto {
        private Long id;
        private Integer codeSno;
        private String codeNm;
        private String codeValue;
        private String useAt;
        private Long prntCodePid;

//        public DetailDto(CommonCode code) {
//            this.id = code.getId();
//            this.codeSno = code.getCodeSno();
//            this.codeNm = code.getCodeNm();
//            this.codeValue = code.getCodeValue();
//            this.useAt = code.getUseAt();
//            this.prntCodePid = code.getPrntCodePid();
//        }
    }

}
