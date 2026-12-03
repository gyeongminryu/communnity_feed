package org.sayscampus.post.domain;

import org.sayscampus.user.domain.User;

public class Post {

    private final Long id;
    //user의 객체 or user id만 갖게? User - 그 안의 메소드들을 쓸 수 있으니까
    private final User author;

    private final PostContent content; //content VO로

    public Post(Long id, User author, PostContent content) {
        //생성자에서 유효성 체크
        if(author == null){
            throw new IllegalArgumentException();
        }

        this.id = id;
        this.author = author;
        this.content = content;
    }
}

//게시글 텍스트/공개 대상을 입력받는다
//존재하는 유저인지 유효성 확인
//사용자가 쓴 게시물이 5글자 500자 이상인지 유효성 확인 //도메인
//게시글 저장