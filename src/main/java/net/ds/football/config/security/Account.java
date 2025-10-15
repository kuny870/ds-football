package net.ds.football.config.security;

import lombok.Getter;
import lombok.Setter;
import net.ds.football.common.enums.UserDvType;

import java.io.Serializable;

@Getter
@Setter
public class Account implements Serializable {
    static final long serialVersionUID = 1L;

    private Long id;
    private UserDvType userDvTy;
    private String userId;
    private String userNm;
    private String tmpPasswordAt;
    private String ctpn;
    private String email;



//    public Account(User user) {
//        this.id = user.getId();
//        this.userDvTy = user.getUserDvTy();
//        this.userId = user.getUserId();
//        this.userNm = user.getUserNm();
//        this.tmpPasswordAt = user.getTmpPasswordAt();
//        this.ctpn = user.getCtpn();
//        this.email = user.getEmail();
//    }

}
