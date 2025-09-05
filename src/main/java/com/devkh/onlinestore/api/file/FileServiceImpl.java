package com.devkh.onlinestore.api.file;

import com.devkh.onlinestore.api.file.web.FileDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {
    @Value("${file.server-path}")
    private String serverPath;

    @Value("${file.base-uri}")
    private String fileBaseUri;

    @Value("${file.download-uri}")
    private String fileDownload;

    @Override
    public List<FileDto> findAll() {
        List<FileDto> fileDtoList = new ArrayList<>();
        Path path = Paths.get(serverPath);
        try {
            Stream<Path> paths = Files.list(path);
            List<Path> pathList = paths.toList();
            for (Path p : pathList) {
                Resource resource = UrlResource.from(p.toUri());
                fileDtoList.add(FileDto.builder()
                        .name(resource.getFilename())
                        .uri(fileBaseUri + resource.getFilename())
                        .download(fileDownload + resource.getFilename())
                        .extension(getExtension(resource.getFilename()))
                        .size(resource.contentLength())
                        .build());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return fileDtoList;
    }

    @Override
    public FileDto findByName(String name) throws IOException {
        Path path = Paths.get(serverPath + name);
        if (Files.exists(path)) {
            // start loading file by name
            Resource resource = UrlResource.from(path.toUri());

            return FileDto.builder()
                    .name(name)
                    .uri(fileBaseUri + name)
                    .download(fileDownload + resource.getFilename())
                    .extension(getExtension(name))
                    .size(resource.contentLength())
                    .build();
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource is not found");
    }

    @Override
    public FileDto uploadSingleFile(MultipartFile file) {
        return save(file);
    }

    @Override
    public List<FileDto> uploadMultipleFile(List<MultipartFile> files) {
        return files.stream()
                .map(this::save)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAll() {
        Path path = Paths.get(serverPath);
        try {
            Stream<Path> paths = Files.list(path);
            List<Path> pathList = paths.toList();
            for (Path p : pathList) {
                Files.delete(p);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteByName(String name) {
        Path path = Paths.get(serverPath + name);
        try {
            boolean isDeleted = Files.deleteIfExists(path);
            if (!isDeleted) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource is not found");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Resource download(String name) {

        Path path = Paths.get(serverPath + name);

        if (Files.exists(path)) {
            // start loading file by name
           return UrlResource.from(path.toUri());
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource is not found");
    }

    private String getExtension(String name) {
        //Get file extension
        int lastDotIndex = name.lastIndexOf(".");
        return name.substring(lastDotIndex + 1);
    }

    private FileDto save(MultipartFile file) {
        //Get file extension
        String extension = this.getExtension(file.getOriginalFilename());

        String name = UUID.randomUUID().toString() + "." + extension;
        String uri = fileBaseUri + name;
        Long size = file.getSize();
        // Create File Path
        Path path = Paths.get(serverPath + name);

        // Copy Path
        try {
            Files.copy(file.getInputStream(), path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return FileDto.builder()
                .name(name)
                .uri(uri)
                .download(fileDownload + name)
                .extension(extension)
                .size(size)
                .build();
    }
}
