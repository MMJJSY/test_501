package com.spring.application.service;

import java.sql.SQLException;
import java.util.List;

import com.spring.application.command.PageMaker;
import com.spring.application.dto.ReplyVO;

public interface ReplyService {

    // 리스트보기
    List<ReplyVO> getReplyList(int bno, PageMaker pageMaker) throws SQLException;

    // 리스트 개수
    int getReplyListCount(int bno) throws SQLException;

    // 등록
    void registReply(ReplyVO reply) throws SQLException;

    // 수정
    void modifyReply(ReplyVO reply) throws SQLException;

    // 삭제
    void removeReply(int rno) throws SQLException;
}
