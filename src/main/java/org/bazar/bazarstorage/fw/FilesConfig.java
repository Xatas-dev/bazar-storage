package org.bazar.bazarstorage.fw;

import lombok.RequiredArgsConstructor;
import org.bazar.bazarstorage.fw.properties.FilesConfigProperties;
import org.bazar.files.sdk.BazarFilesClient;
import org.bazar.files.sdk.BazarFilesClientConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class FilesConfig {
    private final FilesConfigProperties filesConfigProperties;

    @Bean
    public BazarFilesClient bazarFilesClient() {
        BazarFilesClientConfig config = BazarFilesClientConfig.builder(filesConfigProperties.baseUrl())
                .connectTimeout(filesConfigProperties.connectTimeout())
                .readTimeout(filesConfigProperties.readTimeout())
                .maxAttempts(filesConfigProperties.maxAttempts())
                .retryInitialBackoff(filesConfigProperties.retryInitialBackoff())
                .build();
        return BazarFilesClient.create(config);
    }
}
