package org.sayscampus.common.domain;

public class PositiveIntegerCounter {

    private int count;

    public PositiveIntegerCounter() {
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
