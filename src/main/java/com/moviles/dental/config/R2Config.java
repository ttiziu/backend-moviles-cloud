package com.moviles.dental.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

import java.net.URI;

@Configuration
public class R2Config {
    private final URI endpoint;
    private final StaticCredentialsProvider credenciales;
    private final S3Configuration s3Config = S3Configuration.builder().pathStyleAccessEnabled(true).build();

    public R2Config(@Value("${r2.account-id}") String accountId,
                    @Value("${r2.access-key-id}") String accessKeyId,
                    @Value("${r2.secret-access-key}") String secretAccessKey) {
        this.endpoint = URI.create("https://" + accountId + ".r2.cloudflarestorage.com");
        this.credenciales = StaticCredentialsProvider.create(AwsBasicCredentials.create(accessKeyId, secretAccessKey));
    }

    @Bean(destroyMethod = "close")
    S3Client s3Client() {
        // R2 usa la region "auto"
        return S3Client.builder().endpointOverride(endpoint).region(Region.of("auto"))
                .credentialsProvider(credenciales).serviceConfiguration(s3Config).build();
    }

    @Bean(destroyMethod = "close")
    S3Presigner s3Presigner() {
        return S3Presigner.builder().endpointOverride(endpoint).region(Region.of("auto"))
                .credentialsProvider(credenciales).serviceConfiguration(s3Config).build();
    }
}
