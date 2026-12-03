package org.sayscampus.post.domain;

import org.sayscampus.user.domain.User;

public class Comment {

    private final Long id;
    private final User author;
    private final String content;

    public Comment(Long id, User author, String content) {
        if(author == null){
            throw new IllegalArgumentException("Comment author is null");
        }

        if(content == null){
            throw new IllegalArgumentException("Comment content is null");
        }

        this.id = id;
        this.author = author;
        this.content = content;
    }
}
