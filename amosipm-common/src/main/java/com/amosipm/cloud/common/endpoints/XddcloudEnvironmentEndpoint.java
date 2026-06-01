package com.amosipm.cloud.common.endpoints;

import org.springframework.boot.actuate.endpoint.SanitizingFunction;
import org.springframework.boot.actuate.endpoint.Show;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.env.EnvironmentEndpoint;
import org.springframework.core.env.Environment;

@Endpoint(id = "env")
public class XddcloudEnvironmentEndpoint extends EnvironmentEndpoint {

    public XddcloudEnvironmentEndpoint(Environment environment, Iterable<SanitizingFunction> sanitizingFunctions,
        Show showValues) {
        super(environment, sanitizingFunctions, showValues);
    }
}
