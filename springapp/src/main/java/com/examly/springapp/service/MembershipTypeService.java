package com.examly.springapp.service;

import com.examly.springapp.model.MembershipType;
import java.util.List;

public interface MembershipTypeService {
    MembershipType createMembershipType(MembershipType membershipType);
    MembershipType getMembershipTypeById(Long id);
    MembershipType updateMembershipType(Long id, MembershipType membershipType);
    void deleteMembershipType(Long id);
    List<MembershipType> getAllMembershipTypes();
    List<MembershipType> getMembershipTypesByName(String typeName);
    List<MembershipType> getMembershipTypesByPriceRange(Double min, Double max);
    List<MembershipType> getMembershipTypesByPriceLessThan(Double price);
    List<MembershipType> getMembershipTypesByDurationGreaterThan(Integer duration);
}