package org.bazar.bazarstorage.adapter.outbound.rest.files;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bazar.bazarstorage.app.api.files.FilesService;
import org.bazar.files.sdk.BazarFilesClient;
import org.bazar.files.sdk.dto.InitiateUploadCommand;
import org.bazar.files.sdk.dto.InitiateUploadResult;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class FilesServiceImpl implements FilesService {
    private final BazarFilesClient bazarFilesClient;

    @Override
    public InitiateUploadResult initiateUpload(InitiateUploadCommand command) {
        return bazarFilesClient.initiateUpload(command);
    }

    @Override
    public String initiateDownload(UUID fileUuid) {
        return bazarFilesClient.initiateDownload(fileUuid);
    }

    @Override
    public void deleteFileByFileUuid(UUID fileUuid) {
        bazarFilesClient.deleteFileByFileUuid(fileUuid);
    }
}
