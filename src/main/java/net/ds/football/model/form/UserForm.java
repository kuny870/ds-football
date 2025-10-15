package net.ds.football.model.form;

import lombok.Getter;
import lombok.Setter;

public class UserForm {

    @Getter
    @Setter
    public static class SearchForm {
        private String srchWord;
        private String srchField;
        private String srchUseAt;
        private String srchUserId;
        private String srchLa;
        private String srchLo;
    }

    @Getter
    @Setter
    public static class RegisterFrom {
        private String userId;
        private String userNm;
        private String pwd;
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
    }

    @Getter
    @Setter
    public static class ModifyFrom {
        private Long id;
        private String userId;
        private String userNm;
        private String pwd;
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
    }

    @Getter
    @Setter
    public static class PwdFrom {
        private Long id;
        private String userId;
        private String pwd;
        private String email;
    }

}
