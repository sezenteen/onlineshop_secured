package com.exercise.shop.dto;

import com.exercise.shop.model.Product;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Blob;

@Data
public class ImageDto {

    private Long id;
    private String fileName;
    private String downloadUrl;

}
