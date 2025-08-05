package com.mtcoding.springv1.domain.board;

import com.mtcoding.springv1.controller.dto.BoardDetailResponseDTO;
import com.mtcoding.springv1.controller.dto.BoardResponseDTO;
import com.mtcoding.springv1.controller.dto.BoardSaveRequestDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// 비즈니스로직, 트랜잭션관리, 응답DTO 생성
@RequiredArgsConstructor
@Service
public class BoardService {
    private final BoardRespository boardRespository;

    public List<BoardResponseDTO> 게시글목록(){
        List<Board> boardList = boardRespository.findAll();

        List<BoardResponseDTO> resDTO = new ArrayList<>();

        for (Board board : boardList) {
            BoardResponseDTO boardDTO = new BoardResponseDTO();
            boardDTO.setId(board.getId());
            boardDTO.setTitle(board.getTitle());
            resDTO.add(boardDTO);
        }
        return resDTO;
    }

    public BoardDetailResponseDTO 게시글상세(int id){
        Board board = boardRespository.findById(id);
        BoardDetailResponseDTO respDTO = new BoardDetailResponseDTO();
        respDTO.setId(board.getId());
        respDTO.setTitle(board.getTitle());
        respDTO.setContent(board.getContent());

        return respDTO;
    }

    @Transactional
    public void 게시글쓰기(BoardSaveRequestDto boardSaveRequestDto) {  //dto그대로 받는 방법
        boardRespository.save(boardSaveRequestDto.getTitle(), boardSaveRequestDto.getContent());

    }

    @Transactional
    public void 게시글삭제(int id){  //꺼내서 받는 방법
        boardRespository.deleteById(id);
    }

    @Transactional
    public void 게시글수정(int id,String title,String content){
        boardRespository.updateById(id,title,content);
    }

}
