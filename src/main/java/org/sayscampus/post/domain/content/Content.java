package org.sayscampus.post.domain.content;

import org.sayscampus.post.domain.common.DateTimeInfo;

//검증 체크하는 부분을 추상화
public abstract class Content {
    String contentText;
    final DateTimeInfo dateTimeInfo;

    protected Content(String contentText) { //왜 여기가 protected? 자식 클래스에서 호출할 수 있게 하기 위함
        checkText(contentText); //자식의 checkContext를 실행하는 것
        this.contentText = contentText;
        this.dateTimeInfo = new DateTimeInfo();
    }

    public void updateContent(String updateContent){
        checkText(updateContent);
        this.contentText = updateContent;
        dateTimeInfo.updateEditDatetime();
    }

    protected abstract void checkText(String contentText); //왜 여기가 protected? 자식 클래스에서 호출할 수 있게 하기 위함

    public String getContentText() {
        return contentText;
    }
}
