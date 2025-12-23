package hello.hello_spring.repository;

import hello.hello_spring.domain.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {
    Member save(Member member); //save하면 회원이 저장소에 저장됨
    Optional<Member> findById(Long id); //Id가 null일 수도 있기 때문에 옵셔널로 감싸서 처리
    Optional<Member> findByName(String name);
    List<Member> findAll();

}
