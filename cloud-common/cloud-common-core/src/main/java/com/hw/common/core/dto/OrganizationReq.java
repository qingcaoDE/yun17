package com.hw.common.core.dto;

import lombok.Data;



@Data
public class OrganizationReq {

    private String organizationUserIdCard;

    private String organizationUserName;

    private String organizationUserId;

    //    1 ENTERPRISE  2 SELF-EMPLOYED  (个体工商户)

    private Integer organizationType;
    //企业 社会
    private String organizationIdNumber;

    private String organizationName;
}
