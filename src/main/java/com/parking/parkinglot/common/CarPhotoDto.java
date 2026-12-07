package com.parking.parkinglot.common;

public class CarPhotoDto {
    private Long id;
    private String filename;
    private String fileType;
    private byte[] fileContent;

    public CarPhotoDto(Long id, String filename, String filetype, byte[] fileContent) {
        this.fileContent = fileContent;
        this.fileType = fileType;
        this.filename = filename;
        this.id = id;
    }

    public byte[] getFileContent() {
        return fileContent;
    }

    public String getFileType() {
        return fileType;
    }

    public String getFilename() {
        return filename;
    }

    public Long getId() {
        return id;
    }
}
