package org.sayscampus.post.domain;

import org.sayscampus.common.domain.PositiveIntegerCounter;
import org.sayscampus.post.domain.content.PostContent;
import org.sayscampus.post.domain.content.PostPublicationState;
import org.sayscampus.user.domain.User;

public class Post {

    private final Long id;
    //user의 객체 or user id만 갖게? User - 그 안의 메소드들을 쓸 수 있으니까
    private final User author;

    private final PostContent content; //content VO로
    private PostPublicationState state;

    //좋아요 기능
    private final PositiveIntegerCounter likeCount;

    public Post(Long id, User author, PostContent content) {
        //생성자에서 유효성 체크
        if(author == null){
            throw new IllegalArgumentException();
        }

        this.id = id;
        this.author = author;
        this.content = content;
        this.state = PostPublicationState.PUBLIC;


        this.likeCount = new PositiveIntegerCounter();
    }


    //좋아요 자체가 올라감
    //좋아요 누르면 author의 좋아요 게시물 id 목록에 들어가게
    //유효성 검증 - abstract로 빼려나
    public void like(User user){ //좋아요 누른 user를 전달
        if(this.author.equals(user) ){
            throw new IllegalArgumentException();
        }
        //좋아요 누른 게시물인지?

        this.likeCount.increase();
    }


    //좋아요 취소하면 줄어듬
    //좋아요 취소하면 author의 좋아요 게시물 id 목록에서 빠짐

    public void unlike(){
        this.likeCount.decrease();
    }

    //게시물 update
    public void updatePost(User user, String updateContent,PostPublicationState state){
        if(!this.author.equals(user) ){
            throw new IllegalArgumentException();
        }
        this.state = state;

        content.updateContent(updateContent);
    }

}

//게시글 텍스트/공개 대상을 입력받는다
//존재하는 유저인지 유효성 확인
//사용자가 쓴 게시물이 5글자 500자 이상인지 유효성 확인 //도메인
//게시글 저장