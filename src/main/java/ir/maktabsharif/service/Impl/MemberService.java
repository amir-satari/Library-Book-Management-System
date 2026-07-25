package ir.maktabsharif.service.Impl;

import ir.maktabsharif.exception.BookNotFoundException;
import ir.maktabsharif.exception.BusinessException;
import ir.maktabsharif.exception.JpaOperatorException;
import ir.maktabsharif.exception.MemberNotFoundException;
import ir.maktabsharif.model.Member;
import ir.maktabsharif.repository.Impl.MemberRepository;
import ir.maktabsharif.service.GenericService;
//Full name must not be empty.
//• Phone number must not be empty
public class MemberService implements GenericService<Member,Integer> {

    MemberRepository memberRepository;

    public MemberService(){
        memberRepository = new MemberRepository();
    }


    private void validation(Member member){
        if (member.getFullName().isBlank())throw new BusinessException("Member full name is empty");
        if (member.getPhoneNumber().isBlank())throw new BusinessException("Member phone number is empty");
    }

    @Override
    public void save(Member member) {

        try {
            validation(member);
            memberRepository.save(member);
        }catch (BusinessException | JpaOperatorException e){
            throw new  BusinessException("Member doesn't added successfully");
        }
    }

    @Override
    public Member findById(Integer integer) {
        try {
            return memberRepository.findById(integer);
        }catch (MemberNotFoundException e){
            throw new BusinessException("Member not found!");
        }
    }

    @Override
    public Member update(Member member) {
        try {
            validation(member);
            return memberRepository.update(member);
        }catch (MemberNotFoundException | BusinessException e){
            throw new BusinessException("Member not updated");
        }
    }

    @Override
    public void delete(Integer integer) {

        try {
            memberRepository.delete(integer);
        }catch (MemberNotFoundException e){
            throw new BusinessException("Member delete operation failed!");

        }
    }
}
