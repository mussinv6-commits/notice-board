package com.mbc.project.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.mbc.project.dao.CommentDao;
import com.mbc.project.dao.UserMemberDao;
import com.mbc.project.dto.CommentDto;
import com.mbc.project.dto.UserMemberDto;

@Service
@Transactional
public class CommentService {
    
    private final CommentDao dao;
    private final UserMemberDao userDao;
    
    public CommentService(CommentDao dao, UserMemberDao userDao) { 
        this.dao = dao; 
        this.userDao = userDao;
    }
    
    public List<CommentDto> list(Long boardSeq) { 
        return dao.list(boardSeq); 
    }
    
    public boolean write(CommentDto dto) { 
        return dao.write(dto) > 0; 
    }
    
    public boolean update(Long seq, String writerId, String content) {
        CommentDto comment = dao.findById(seq);
        if (comment == null || !comment.getWriterId().equals(writerId)) return false;
        
        CommentDto dto = new CommentDto();
        dto.setSeq(seq);
        dto.setWriterId(writerId);
        dto.setContent(content);
        return dao.update(dto) > 0;
    }
    
    public boolean delete(Long seq, String writerId) {
        CommentDto comment = dao.findById(seq);
        if (comment == null) return false;
        
        UserMemberDto user = userDao.findById(writerId);
        boolean isAdmin = (user != null && user.getAuth() == 1);
        
        if (!comment.getWriterId().equals(writerId) && !isAdmin) return false;
        
        return dao.delete(seq) > 0;
    }
}
