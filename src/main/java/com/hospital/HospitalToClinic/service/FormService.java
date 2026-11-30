package com.hospital.HospitalToClinic.service;

import com.hospital.HospitalToClinic.Alerts.NotificationService;
import com.hospital.HospitalToClinic.dto.FormInfoDTO;
import com.hospital.HospitalToClinic.entity.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FormService {
    @Autowired
    private NotificationService notifications;

    public void sendFormInfo(FormInfoDTO formInfoDTO) {

        String hospitalDepMsg = notifications.hospitalDep(formInfoDTO);
        String topic = formInfoDTO.getHospital_name().split(" ")[0] + "refNotif";
        notifications.sendNotification(topic, hospitalDepMsg);

        String clinicMsg = notifications.msgToClinic(formInfoDTO);
        String clinicTopic = formInfoDTO.getReceivingFacility().split(" ")[0] + "refNotif";
        notifications.sendNotification(clinicTopic, clinicMsg);
    }

    public FormInfoDTO getFormInfo(Users user) {
        return new FormInfoDTO(user.getName() + " " + user.getSurname(), user.getHPCSA_NUM(), user.getPrNo());
    }
}
