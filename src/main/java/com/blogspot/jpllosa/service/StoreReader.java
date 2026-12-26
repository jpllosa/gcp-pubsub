package com.blogspot.jpllosa.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import com.blogspot.jpllosa.model.Store;
import com.google.cloud.spring.storage.GoogleStorageResource;
import com.google.cloud.storage.Storage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class StoreReader {

    String filePath = "src/main/resources/stores.csv";
    List<Store> stores = new ArrayList<>();

    @Value("${gcs.uri}")
    private String gsUri;

    private Storage storage;
    private GoogleStorageResource gsResource;

    public StoreReader(Storage storage) {
//        readStores();
        this.storage = storage;
    }

    @PostConstruct
    private void init() {
        this.gsResource = new GoogleStorageResource(this.storage, gsUri);
        readGcsStores();
    }

    private void readGcsStores() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(gsResource.getInputStream()))) {
            String line;
            // Skip the header line
            br.readLine();
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue; // Skip empty lines
                }
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    stores.add(new Store(parts[0].trim(), parts[1].trim()));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading GCS file: " + e.getMessage());
        }
    }
    private void readStores() {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // Skip the header line
            br.readLine();
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue; // Skip empty lines
                }
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    stores.add(new Store(parts[0].trim(), parts[1].trim()));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public List<Store> getStores() {
        return stores;
    }

    public void refetchStores() {
        stores.clear();
        readGcsStores();
    }
}
