package org.sayscampus.user.domain;

import org.sayscampus.common.domain.PositiveIntegerCounter;

import java.util.Objects;

public class User {
    private final Long id;
    private final UserInfo userInfo;
    private final PositiveIntegerCounter followingCounter; //얼마나 팔로잉을 하고 있느닞
    private final PositiveIntegerCounter followerCounter; //얼마나 팔로잉을 하고 있느닞


    public User(Long id, UserInfo userInfo) {
        this.id = id;
        this.userInfo = userInfo; //UserInfo info = new UserInfo("김철수", "profile.jpg");가 전달되는 셈
        this.followingCounter = new PositiveIntegerCounter(); //전달 받은 거 없으니
        this.followerCounter = new PositiveIntegerCounter();
    }

    //follow라는 행동을 하니까 여기에 들어가는건가?
    public void follow(User targetUser) {
        if(targetUser.equals(this)) {
            throw new IllegalArgumentException("Can't follow self");
        }

        //팔로잉 카운트와 팔로우 카운트 확인 - 매번 증감하면서 같은 검증하는 것보다 VO로 생성 예정
        //1. 내가 팔로잉 하는 수 증가
        followingCounter.increase();

        //2. 팔로우 대상의 팔로워 수 증가
        targetUser.increaseFollwerCount();
    }


    public void unfollow(User targetUser) {
        if(this.equals(targetUser)) {
            throw new IllegalArgumentException("Can't follow self");
        }

        //팔로잉 카운트와 팔로우 카운트 확인 - 매번 증감하면서 같은 검증하는 것보다 VO로 생성 예정
        //1. 내가 팔로잉 하는 수 감소
        followingCounter.decrease();

        //2. 팔로우 대상의 팔로워 수 감소
        targetUser.decreaseFollwerCount();
    }


    private void increaseFollwerCount(){
        followerCounter.increase();
    }


    private void decreaseFollwerCount(){
        followerCounter.decrease();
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

    public Long getId() {
        return id;
    }
}
