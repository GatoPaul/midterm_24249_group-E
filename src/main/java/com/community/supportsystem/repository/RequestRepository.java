package com.community.supportsystem.repository;

import com.community.supportsystem.model.Request;
import com.community.supportsystem.model.RequestStatus;
import com.community.supportsystem.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RequestRepository extends JpaRepository<Request, Long> {
    
    // Find by status
    List<Request> findByStatus(RequestStatus status);
    
    // Find by requester
    List<Request> findByRequester(User requester);
    
    // Find by requester and skill
    List<Request> findByRequesterAndSkill(User requester, com.community.supportsystem.model.Skill skill);
    
    // Find by requester ID
    List<Request> findByRequesterUserId(Long requesterId);
    
    // Find pending requests
    List<Request> findByStatusOrderByCreatedAtDesc(RequestStatus status);
    
    // Check if request exists by title and requester
    boolean existsByTitleAndRequester(String title, User requester);
    
    // Find requests created after specific date
    List<Request> findByCreatedAtAfter(LocalDateTime date);
    
    // Find requests by location province
    @Query("SELECT r FROM Request r WHERE r.requester.location.province = :province OR r.requester.province = :province")
    List<Request> findByLocationProvince(@Param("province") String province);
    
    // Find pending requests by province (both location.province and requester.province)
    @Query("SELECT r FROM Request r WHERE r.status = 'PENDING' AND (r.requester.location.province = :province OR r.requester.province = :province) ORDER BY r.createdAt DESC")
    List<Request> findPendingRequestsByProvince(@Param("province") String province);
    
    // Find with pagination and sorting
    Page<Request> findByStatusAndRequester_Location_Province(RequestStatus status, String province, Pageable pageable);
    
    // Count requests by status
    long countByStatus(RequestStatus status);
    
    // Find requests by title containing (case insensitive)
    List<Request> findByTitleContainingIgnoreCase(String title);
    
    // Find recent requests (last 7 days)
    @Query("SELECT r FROM Request r WHERE r.createdAt >= :weekAgo ORDER BY r.createdAt DESC")
    List<Request> findRecentRequests(@Param("weekAgo") LocalDateTime weekAgo);
    
    // Paginated queries
    Page<Request> findByStatus(RequestStatus status, Pageable pageable);
    Page<Request> findByRequesterUserId(Long requesterId, Pageable pageable);
    Page<Request> findByRequesterUserIdAndStatus(Long requesterId, RequestStatus status, Pageable pageable);
    
    // Count methods for stats
    long countByRequesterUserId(Long requesterId);
    long countByRequesterUserIdAndStatus(Long requesterId, RequestStatus status);
    
    // Analytics methods
    @Query("SELECT COUNT(r) FROM Request r WHERE r.requester.province = :province")
    long countByProvince(@Param("province") String province);
    
    @Query("SELECT COUNT(r) FROM Request r WHERE r.requester.province = :province AND r.status = :status")
    long countByProvinceAndStatus(@Param("province") String province, @Param("status") String status);
    
    long countByStatus(String status);
}
