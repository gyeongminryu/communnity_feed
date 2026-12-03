package org.sayscampus.post.domain;
import org.sayscampus.post.domain.content.Content;

public class CommentContent extends Content{
    private static final int MAX_COMMENT_LENGTH = 100;

    public CommentContent(String content) {
        super(content);
    }

    @Override
    protected void checkText(String contentText) {
        if(contentText == null || contentText.isEmpty()) {
            throw new IllegalArgumentException();
        }

        if(contentText.length() > MAX_COMMENT_LENGTH) {
            throw new IllegalArgumentException();
        }

    }


}
