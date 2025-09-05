package com.devkh.onlinestore.api.file.web;

import lombok.Builder;

@Builder
public record FileDto(String name,
                      String uri,
                      String download,
                      Long size,
                      String extension
                      ) {
}
