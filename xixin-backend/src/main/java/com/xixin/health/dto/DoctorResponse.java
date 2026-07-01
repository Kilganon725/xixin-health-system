package com.xixin.health.dto;

import com.xixin.health.po.Doctor;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorResponse {
    private Integer docId;
    private String docCode;
    private String realName;
    private Integer sex;
    private Integer deptno;

    public static DoctorResponse from(Doctor doctor) {
        if (doctor == null) {
            return null;
        }
        return new DoctorResponse(doctor.getDocId(), doctor.getDocCode(), doctor.getRealName(),
                doctor.getSex(), doctor.getDeptno());
    }
}
