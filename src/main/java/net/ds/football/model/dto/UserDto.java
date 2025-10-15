package net.ds.football.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class UserDto {

    @Getter
    @Setter
    public static class ListDto {
        private Long id;
        private String userId;
        private String userNm;
        private LocalDate useStYmd;
        private String ctpn;
        private String email;
        private String useAt;
        private LocalDateTime regDtm;

        private String bizno;
        private String adres;
        private String dtlAdres;
        private String mainTelno;
        private String rprsntvNm;
    }

    @Getter
    @Setter
    public static class DetailDto {
        private Long id;
        private String userId;
        private String userNm;
        private String ctpn;
        private String email;
        private String useAt;

//        public DetailDto(User user) {
//            this.id = user.getId();
//            this.userId = user.getUserId();
//            this.userNm = user.getUserNm();
//            this.ctpn = user.getCtpn();
//            this.email = user.getEmail();
//            this.useAt = user.getUseAt();
//        }
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class DetailWithCompanyDto {
        private Long id;
        private String userId;
        private String userNm;
        private String ctpn;
        private String email;
        private String useAt;

        private String bizno;
        private String rprsntvNm;
        private String zip;
        private String adres;
        private String dtlAdres;
        private String mainTelno;
        private String bankNm;
        private String acntNo;

//        public DetailWithCompanyDto(User user) {
//            this.id = user.getId();
//            this.userId = user.getUserId();
//            this.userNm = user.getUserNm();
//            this.ctpn = user.getCtpn();
//            this.email = user.getEmail();
//            this.useAt = user.getUseAt();
//        }
    }

    @Getter
    @Setter
    public static class MappingDto {
        private Long id;
        private String userNm;
        private String adres;
        private String dtlAdres;
        private Double distance;
    }

}
