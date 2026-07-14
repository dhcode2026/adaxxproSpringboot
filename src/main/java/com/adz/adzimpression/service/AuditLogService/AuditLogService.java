package com.adz.adzimpression.service.AuditLogService;

import com.adz.adzimpression.payload.auditinglog.ApiResponseAuditingLog;
import com.adz.adzimpression.payload.auditinglog.AuditinglogDatewiseRequest;

public interface AuditLogService {

    ApiResponseAuditingLog getalllogs(AuditinglogDatewiseRequest auditinglogDatewiseRequest);


}
