package net.ds.football.common.enums;

public enum UserDvType {

    USER("사용자"),
    MEMBER("회원사"),
    MANAGER("관리자");

    final private String name;

    public String getName() {
        return name;
    }

    UserDvType(String name) {
        this.name = name;
    }

}
