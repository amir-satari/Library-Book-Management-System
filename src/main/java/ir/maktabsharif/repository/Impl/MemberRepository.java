package ir.maktabsharif.repository.Impl;

import ir.maktabsharif.exception.BookNotFoundException;
import ir.maktabsharif.exception.JpaOperatorException;
import ir.maktabsharif.exception.MemberNotFoundException;
import ir.maktabsharif.model.Book;
import ir.maktabsharif.model.Member;
import ir.maktabsharif.repository.interfaces.MemberGenericRepository;
import ir.maktabsharif.util.JPAConnection;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class MemberRepository implements MemberGenericRepository {

    @Override
    public void save(Member member) {
        EntityManager em = JPAConnection.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(member);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()){
                tx.rollback();
            }
            throw new JpaOperatorException("The Member was not added");
        }finally {
            em.close();
        }

    }

    @Override
    public Member findById(Integer integer) {
        EntityManager em = JPAConnection.createEntityManager();
        Member member = em.find(Member.class,integer);
        if (member != null) return member;
        throw new MemberNotFoundException("Member not found");

    }

    @Override
    public Member update(Member member) {
        EntityManager em = JPAConnection.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Member member1 = findById(member.getId());

            member1.setFullName(member.getFullName());
            member1.setPhoneNumber(member.getPhoneNumber());

            tx.commit();

            return member;
        } catch (Exception e) {
            if (tx.isActive()){
                tx.rollback();
            }
            throw new MemberNotFoundException("Member not found");
        }

    }

    @Override
    public void delete(Integer integer) {
        EntityManager em = JPAConnection.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Member member = findById(integer);
            em.remove(member.getId());
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()){
                tx.rollback();
            }
            throw new MemberNotFoundException("Member not found exception for delete");
        }
    }
}
