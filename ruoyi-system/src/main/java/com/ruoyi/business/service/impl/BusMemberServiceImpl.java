package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusMemberMapper;
import com.ruoyi.system.domain.BusMember;
import com.ruoyi.system.service.IBusMemberService;

/**
 * 会员信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@Service
public class BusMemberServiceImpl implements IBusMemberService 
{
    @Autowired
    private BusMemberMapper busMemberMapper;

    /**
     * 查询会员信息
     * 
     * @param memberId 会员信息主键
     * @return 会员信息
     */
    @Override
    public BusMember selectBusMemberByMemberId(Long memberId)
    {
        return busMemberMapper.selectBusMemberByMemberId(memberId);
    }

    /**
     * 查询会员信息列表
     * 
     * @param busMember 会员信息
     * @return 会员信息
     */
    @Override
    public List<BusMember> selectBusMemberList(BusMember busMember)
    {
        return busMemberMapper.selectBusMemberList(busMember);
    }

    /**
     * 新增会员信息
     * 
     * @param busMember 会员信息
     * @return 结果
     */
    @Override
    public int insertBusMember(BusMember busMember)
    {
        return busMemberMapper.insertBusMember(busMember);
    }

    /**
     * 修改会员信息
     * 
     * @param busMember 会员信息
     * @return 结果
     */
    @Override
    public int updateBusMember(BusMember busMember)
    {
        return busMemberMapper.updateBusMember(busMember);
    }

    /**
     * 批量删除会员信息
     * 
     * @param memberIds 需要删除的会员信息主键
     * @return 结果
     */
    @Override
    public int deleteBusMemberByMemberIds(Long[] memberIds)
    {
        return busMemberMapper.deleteBusMemberByMemberIds(memberIds);
    }

    /**
     * 删除会员信息信息
     * 
     * @param memberId 会员信息主键
     * @return 结果
     */
    @Override
    public int deleteBusMemberByMemberId(Long memberId)
    {
        return busMemberMapper.deleteBusMemberByMemberId(memberId);
    }
}
