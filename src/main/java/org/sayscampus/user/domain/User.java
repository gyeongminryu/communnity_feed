package org.sayscampus.user.domain;

import java.util.Objects;

public class User {
    private final Long id;
    private final UserInfo userInfo;


    public User(Long id, UserInfo userInfo) {
        this.id = id;
        this.userInfo = userInfo; //UserInfo info = new UserInfo("김철수", "profile.jpg");가 전달되는 셈
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
