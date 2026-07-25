package ir.maktabsharif.repository.Impl;

import ir.maktabsharif.model.Member;
import ir.maktabsharif.repository.interfaces.MemberGenericRepository;
import ir.maktabsharif.util.JPAConnection;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class MemberRepository implements MemberGenericRepository {

    @Override
    public Boolean save(Member member) {
        return null;
    }

    @Override
    public Member findById(Integer integer) {
        return null;
    }

    @Override
    public Member update(Member member) {
        return null;
    }

    @Override
    public Boolean delete(Integer integer) {
        return null;
    }
}
