package com.amosipm.cloud.common.context;

public class XddCloudContextUtils {

    public static String getApplication() {
        return SpringContextUtils.getProperty("spring.application.name");
    }
}
