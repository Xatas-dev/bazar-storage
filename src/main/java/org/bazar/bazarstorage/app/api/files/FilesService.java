package org.bazar.bazarstorage.app.api.files;

import org.bazar.files.sdk.dto.InitiateUploadCommand;
import org.bazar.files.sdk.dto.InitiateUploadResult;

import java.util.UUID;

public interface FilesService {
    InitiateUploadResult initiateUpload(InitiateUploadCommand command);

    String initiateDownload(UUID fileUuid);

    void deleteFileByFileUuid(UUID fileUuid);
}
