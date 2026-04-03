package kr.or.ddit.vo.security;

import kr.or.ddit.vo.crud.CrudMember;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;

@Getter
public class CustomUser extends User {

    private CrudMember member;

    public CustomUser(String username, String password, Collection<? extends GrantedAuthority> authorities) {
        super(username, password, authorities);
    }

    public CustomUser(CrudMember member) {
        super(member.getUserId(), member.getUserPw(),
                member.getAuthList().stream().map(auth ->
                        new SimpleGrantedAuthority(auth.getAuth())).collect(Collectors.toList()));
        this.member = member;

//        for(int i = 0; i <member.getAuthList().size() ;i++){
//            String authority = member.getAuthList().get(i).getAuth();
//            SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority(authority);
//            Collection<GrantedAuthority> authorities =new ArrayList<GrantedAuthority>();
//            authorities.add(simpleGrantedAuthority);
//        }
    }
}
