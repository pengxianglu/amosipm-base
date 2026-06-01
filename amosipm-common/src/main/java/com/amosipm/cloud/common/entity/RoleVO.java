package com.amosipm.cloud.common.entity;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @TableName xdd_role_t
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleVO extends BaseVO implements Serializable {

    /**
     * 角色id
     */
    @Schema(description = "角色id")
    private String roleId;

    /**
     * 角色名
     */
    @Schema(description = "角色名")
    private String roleName;

    /**
     * Key值
     */
    @Schema(description = "Key值")
    private String roleCode;

    /**
     * 描述
     */
    @Schema(description = "描述")
    private String details;

    /**
     * 是否可用
     */
    @Schema(description = "是否可用")
    private Integer enable;

    /**
     * 角色类型，1：菜单权限角色 ，2：数据权限角色
     */
    @Schema(description = "角色类型，1：菜单权限角色 ，2：数据权限角色")
    private Integer roleType;


    private static final long serialVersionUID = 1L;

}