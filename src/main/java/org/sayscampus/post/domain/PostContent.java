package org.sayscampus.post.domain;

public class PostContent extends Content{
    private final String content;

    public PostContent(String content) {
        if(content == null || content.length() >= 5 && content.length() <= 500){
            throw new IllegalArgumentException();
        }
        this.content = content;
    }

    @Override
    public void checkTest() {

    }
}
