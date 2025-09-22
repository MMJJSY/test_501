package com.spring.application.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class ReplyVO {
    private int rno; 			//고유번호
	private int bno;			//게시글번호
	private String replytext;	//댓글내용
	private String replyer;		//작성자
	private Date regdate;		//등록일
	
	@JsonFormat(pattern = "yyyy-MM-dd",shape = JsonFormat.Shape.STRING)
	public Date getRegdate(){
		return this.regdate;
	}
	
	
	//getTime()형태로 변환 : javascript쪽에서 Date()로 변환하기 위해
	// public long getRegdate(){
	// 	return this.regdate.getTime();
	// }
}