//package net.ds.football.service;
//
//import com.querydsl.core.BooleanBuilder;
//import com.querydsl.core.types.Projections;
//import com.querydsl.jpa.impl.JPAQueryFactory;
//import lombok.RequiredArgsConstructor;
//import net.ds.football.common.enums.UserDvType;
//import net.ds.football.common.utils.NullHelper;
//import net.ds.football.config.security.Account;
//import net.ds.football.model.dto.UserDto;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//@Transactional(readOnly = true)
//public class MemberService {
//
//    private final JPAQueryFactory queryFactory;
//
//    public List<UserDto.ListDto> list(String srchWord, Account account) {
//        QUser qUser = QUser.user;
//
//        BooleanBuilder where = new BooleanBuilder();
//        where.and(qUser.id.ne(account.getId())
//                .and(qUser.userDvTy.eq(UserDvType.MEMBER))
//                .and(qUser.delAt.eq("N"))
//                .and(qUser.useAt.eq("Y"))
//        );
//        if (!NullHelper.isEmpty(srchWord)) {
//            where.and(qUser.userNm.contains(srchWord)
//            );
//        }
//
//        return queryFactory
//                .select(Projections.fields(UserDto.ListDto.class,
//                        qUser.id,
//                        qUser.userNm
//                ))
//                .from(qUser)
//                .where(where)
//                .fetch();
//    }
//
//}
