package org.sayscampus.user.domain;

public class UserRelationCounter {
    private int count;

    public UserRelationCounter() {
        count = 0;
    }

    public void increase(){
        count++;
    }

    public void decrease(){
        if(count <= 0) {
            throw new IllegalArgumentException("Can't decrease");
        }

        count--;
    }
}
