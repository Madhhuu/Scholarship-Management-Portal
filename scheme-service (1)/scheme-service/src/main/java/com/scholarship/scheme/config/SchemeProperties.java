
package com.scholarship.scheme.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "scholarship")
public class SchemeProperties {

    private String serviceName;
    private int maxSchemesPerPage;
    private String supportEmail;

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public int getMaxSchemesPerPage() {
        return maxSchemesPerPage;
    }

    public void setMaxSchemesPerPage(int maxSchemesPerPage) {
        this.maxSchemesPerPage = maxSchemesPerPage;
    }

    public String getSupportEmail() {
        return supportEmail;
    }

    public void setSupportEmail(String supportEmail) {
        this.supportEmail = supportEmail;
    }
}
