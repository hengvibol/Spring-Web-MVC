package com.devkh.onlinestore.api.file;

import com.devkh.onlinestore.api.file.web.FileDto;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface FileService {
    List<FileDto> findAll();
    FileDto findByName(String name) throws IOException;
    FileDto uploadSingleFile(MultipartFile file);

    List<FileDto> uploadMultipleFile(List<MultipartFile> files);

    void deleteAll();

    void deleteByName(String name);

    Resource download(String name);

}
