package com.xc.hibernatetypecontribution;

import org.hibernate.boot.model.TypeContributions;
import org.hibernate.boot.model.TypeContributor;
import org.hibernate.service.ServiceRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Bug reappears
 */
public class DcTypeContributor implements TypeContributor {

    private static final Logger log = LoggerFactory.getLogger(DcTypeContributor.class);

    int times;

    @Override
    public void contribute(TypeContributions typeContributions, ServiceRegistry serviceRegistry) {
        ++times;
        if (times > 1) {
            log.warn("{} repeat Perform {} times", getClass(), times);
        } else {
            log.info("{} Perform {} times", getClass(), times);
        }
    }
}
