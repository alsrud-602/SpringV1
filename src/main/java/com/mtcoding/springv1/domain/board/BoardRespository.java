package com.mtcoding.springv1.domain.board;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor // 생성자 주입 하기싫으면 final와 어노테이션 지우고 생성자 만들기
@Repository //db와 연결하는 객체
public class BoardRespository {
    private final EntityManager em;

    public void deleteById(int id){
        Query query = em.createNativeQuery("delete from board_tb where id = ?");
        query.setParameter(1, id);
        query.executeUpdate();
    }

    public void updateById(int id, String title, String content){
        Query query = em.createNativeQuery("update board_tb set title=?,content=? where id=?");
        query.setParameter(1, title);
        query.setParameter(2, content);
        query.setParameter(3, id);
        query.executeUpdate();
    }

    public void save(String title, String content){
        Query query = em.createNativeQuery("insert into board_tb(title,content) values(?,?)");
        query.setParameter(1, title);
        query.setParameter(2, content);
        query.executeUpdate();  //insert,update,delete시에 사용!! 데이터베이스를 변경할때 , 변경된 횟쉬를 리턴(성공:1,실패:0,오류:-1)
    }


    public List<Board> findAll() {
        Query query = em.createNativeQuery("select id,title,content from board_tb order by id desc");

        List<Object[]> obsList = query.getResultList();

        List<Board> boardList = new ArrayList<>(); //List<Object[]>에 있는걸 파싱해서 board객체로 만들어줌
        for(Object[] obs : obsList){
            Integer v1 = (Integer) obs[0];  //파싱
            String v2 = (String) obs[1];
            String v3 = (String) obs[2];
            Board board = new Board(v1, v2, v3);
            boardList.add(board);
        }

        return boardList;
    }

    public List<Board> findAllV2() {
        Query query = em.createNativeQuery("select id,title,content from board_tb order by id desc",Board.class);
        return query.getResultList();
    }

    //db에서 id로 조회해서 board로 매핑해서 리턴하기
    public Board findById(int id) {
        Query query = em.createNativeQuery("select id,title,content from board_tb where id = ?");
        query.setParameter(1, id);

        try{
            Object[] obs = (Object[]) query.getSingleResult();  //파싱

            Integer v1 = (Integer) obs[0];  //파싱
            String v2 = (String) obs[1];
            String v3 = (String) obs[2];

            //System.out.println("id:"+ v1);
            //System.out.println("title:"+ v2);
            //System.out.println("content:"+ v3);

            // Entity Object Mapping
            Board board = new Board(v1, v2, v3);
            return board;

        }catch (RuntimeException e){
            return null;
        }


    }

    public Board findByIdV2(int id) {
        Query query = em.createNativeQuery("select id,title,content from board_tb where id = ?",Board.class);  //board.class와 쿼리문의 타입이 같아야하고 board에@Entity이 붙어있어야한다.
        query.setParameter(1, id);

        try{
            return (Board) query.getSingleResult();
        }catch (RuntimeException e){
            return null;
        }

    }

}
