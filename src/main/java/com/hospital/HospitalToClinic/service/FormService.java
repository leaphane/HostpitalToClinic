package com.hospital.HospitalToClinic.service;

import com.hospital.HospitalToClinic.dto.FormInfoDTO;
import com.hospital.HospitalToClinic.entity.Users;
import org.springframework.stereotype.Service;

@Service
public class FormService {

    public void sendFormInfo(FormInfoDTO formInfoDTO) {
        //this method will be doing the queue thing
    }

    public FormInfoDTO getFormInfo(Users user) {
        return new FormInfoDTO(user.getName(), user.getHPCSA_NUM(), user.getPrNo());
    }
}
