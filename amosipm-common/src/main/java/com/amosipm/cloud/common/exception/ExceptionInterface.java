package com.amosipm.cloud.common.exception;

/**
 * 异常统计接口
 *
 * @author Zeki
 */
public interface ExceptionInterface {

    /**
     * 获取错误码
     *
     * @return 错误码
     */
    int getErrorCode();

    /**
     * 获取异常信息
     *
     * @return 异常信息
     */
    String getErrorMessage();
}
