package com.adz.adzimpression.service.AuditLogService;

import com.adz.adzimpression.payload.auditinglog.ApiResponseAuditingLog;
import com.adz.adzimpression.payload.auditinglog.AuditinglogDatewiseRequest;
import com.adz.adzimpression.payload.auditinglog.InformationAuditing;
import org.springframework.data.domain.Page;

public interface AuditLogService {

    Page<InformationAuditing> getalllogs(AuditinglogDatewiseRequest auditinglogDatewiseRequest, int page, int size);

}
