package com.deloitte.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.IssueDto;

@FeignClient(name="issue-service", path="/api/issues")
public interface IssueFeign {

    // mirrors IssueController: GET /api/issues/owner/{ownerId}
    @GetMapping("/owner/{ownerId}")
    List<IssueDto> findByOwnerId(@PathVariable long ownerId);

    // mirrors IssueController: GET /api/issues/assignee/{assigneeId}
    @GetMapping("/assignee/{assigneeId}")
    List<IssueDto> findByAssigneeId(@PathVariable long assigneeId);
	
}
