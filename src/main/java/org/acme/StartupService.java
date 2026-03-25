
package org.acme;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;
import io.quarkus.scheduler.Scheduled;

@ApplicationScoped
public class StartupService {
    
    private static final Logger LOG = Logger.getLogger(StartupService.class);
    
    @ConfigProperty(name = "quarkus.application.name")
    String appName;
    
    void onStart(@Observes StartupEvent event) {
        LOG.info("========================================");
        LOG.info(appName + " has started!");
        LOG.info("========================================");
    }

    @Scheduled(every = "1s")
    // @Scheduled(cron = "0 */1 * * * ?")
    void run() {
        LOG.info("========================================");
        LOG.info(appName + " has started!");
        LOG.info("========================================");
    }
}