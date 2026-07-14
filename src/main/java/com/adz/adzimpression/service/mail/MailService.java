package com.adz.adzimpression.service.mail;

import com.adz.adzimpression.payload.mail.ApiRequestMail;

public interface MailService {
    String sendMail(ApiRequestMail apiRequestMail);
}
