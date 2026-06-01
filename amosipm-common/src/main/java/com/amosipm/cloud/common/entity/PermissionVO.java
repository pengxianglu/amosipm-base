package com.amosipm.cloud.common.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PermissionVO extends BaseVO {

    private String permissionId;

    private String resourceCode;

    private String resourceDescription;

    private String operationCode;

    private String operationDescription;

    private String applciationName;

    private int enable;

    private String remark;
}
