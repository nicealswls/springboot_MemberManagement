package hello.hello_spring.domain;

public class Member {

    private Long id; //시스템이 저장하는 id값
    private String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName(){
        return name;
    }
}
