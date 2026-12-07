package org.sayscampus.post.domain.comment;

import org.sayscampus.common.domain.PositiveIntegerCounter;
import org.sayscampus.post.domain.Post;
import org.sayscampus.post.domain.content.CommentContent;
import org.sayscampus.user.domain.User;

public class Comment{

    private final Long id;
    private Post post;
    private final User author;
    private final CommentContent content;
    private final PositiveIntegerCounter likeCount;

    public Comment(Long id, Post post, User author, CommentContent content) {
        if(author == null){
            throw new IllegalArgumentException("Comment author is null");
        }

        if(content == null){
            throw new IllegalArgumentException("Comment content is null");
        }

        this.id = id;
        this.post = post;
        this.author = author;
        this.content = content;
        this.likeCount = new PositiveIntegerCounter();
    }


    public void like(User user){ //좋아요 누른 user를 전달
        if(this.author.equals(user) ){
            throw new IllegalArgumentException();
        }
        this.likeCount.increase();
    }


    public void unlike(){ //사용자 입장이 아닌 글
        this.likeCount.decrease();
    }

    //업데이트
    public void updateComment(User author, String updateContent){
        if(!this.author.equals(author)){
            throw new IllegalArgumentException();
        }

        this.content.updateContent(updateContent);
    }
}
