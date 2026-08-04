package com.mbc.project.dto;

import java.util.Date;

public class CommentDto {
    private Long seq;
    private Long boardSeq; // 게시글 번호
    private String writerId; // 작성자
    private String content; // 댓글 내용
    private Date wdate; // 작성일

    public Long getSeq() { return seq; }
    public void setSeq(Long seq) { this.seq = seq; }

    public Long getBoardSeq() { return boardSeq; }
    public void setBoardSeq(Long boardSeq) { this.boardSeq = boardSeq; }

    public String getWriterId() { return writerId; }
    public void setWriterId(String writerId) { this.writerId = writerId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Date getWdate() { return wdate; }
    public void setWdate(Date wdate) { this.wdate = wdate; }
}
