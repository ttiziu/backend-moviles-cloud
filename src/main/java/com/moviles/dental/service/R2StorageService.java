package com.moviles.dental.service;

import com.moviles.dental.dto.ReciboUrlResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

import java.io.InputStream;
import java.time.Duration;
import java.time.Instant;

/** Cloudflare R2 usa la API de S3. El bucket es privado: se entregan URLs firmadas temporales. */
@Service
public class R2StorageService {
    private static final Duration DURACION_URL = Duration.ofMinutes(15);

    private final S3Client s3;
    private final S3Presigner presigner;
    private final String bucket;

    public R2StorageService(S3Client s3, S3Presigner presigner, @Value("${r2.bucket}") String bucket) {
        this.s3 = s3;
        this.presigner = presigner;
        this.bucket = bucket;
    }

    public void subir(String clave, String contentType, InputStream datos, long tamano) {
        s3.putObject(b -> b.bucket(bucket).key(clave).contentType(contentType),
                RequestBody.fromInputStream(datos, tamano));
    }

    public void eliminar(String clave) {
        s3.deleteObject(b -> b.bucket(bucket).key(clave));
    }

    public ReciboUrlResponse urlFirmada(String clave) {
        var firmada = presigner.presignGetObject(b -> b
                .signatureDuration(DURACION_URL)
                .getObjectRequest(g -> g.bucket(bucket).key(clave)));
        return new ReciboUrlResponse(firmada.url().toString(), Instant.now().plus(DURACION_URL));
    }
}
