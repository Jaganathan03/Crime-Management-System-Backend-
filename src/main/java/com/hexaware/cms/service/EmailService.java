package com.hexaware.cms.service;

import com.hexaware.cms.dto.EmailLogDTO;
import com.hexaware.cms.model.EmailLog;

public interface EmailService {

    boolean sendEmail(EmailLogDTO emailLogDTO);

}