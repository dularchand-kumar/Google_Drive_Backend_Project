package com.dular.Drive_Backend_Project.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dular.Drive_Backend_Project.entity.FileEntity;
import com.dular.Drive_Backend_Project.repository.FileRepository;

@Service
public class FileServiceStorage {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final FileRepository fileRepository;

    public FileServiceStorage(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }


//    public String saveFile(MultipartFile file,Long parentFolderId) throws IOException
//    {
//        Path uploadPath = Paths.get(uploadDir);
//        if(!Files.exists(uploadPath))
//        {
//            Files.createDirectories(uploadPath);
//        }
//        //filename
//        String fileName=file.getOriginalFilename();
//        Path filePath=uploadPath.resolve(fileName);
//        Files.copy(file.getInputStream(),filePath, StandardCopyOption.REPLACE_EXISTING);
//
//        //meta data for db
//        FileEntity fileEntity=new FileEntity();
//        fileEntity.setName(fileName);
//        fileEntity.setPath(filePath.toString());
//        fileEntity.setSize(file.getSize());
//        fileEntity.setType("file");
//        fileEntity.setParentFolderId(parentFolderId);
//        fileEntity.setCreatedAt(LocalDateTime.now());
//
//        fileRepository.save(fileEntity);
//
//        return "File uploaded Successfully!";
//
//        /*
//          Homework
//          1. place upload logic in try catch and handle expection it occurs
//         */
//
//    }
    
    public String saveFile(MultipartFile file, Long parentFolderId) {

        try {

        	 Path uploadPath = Paths.get(uploadDir);
       if(!Files.exists(uploadPath))
       {
            Files.createDirectories(uploadPath);
          }
         //filename
          String fileName=file.getOriginalFilename();
         Path filePath=uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(),filePath, StandardCopyOption.REPLACE_EXISTING);
  
          //meta data for db
          FileEntity fileEntity=new FileEntity();
          fileEntity.setName(fileName);
          fileEntity.setPath(filePath.toString());
        fileEntity.setSize(file.getSize());
        fileEntity.setType("file");
          fileEntity.setParentFolderId(parentFolderId);
         fileEntity.setCreatedAt(LocalDateTime.now());
  
       fileRepository.save(fileEntity);
   
         return "File uploaded Successfully!";

        } catch (IOException e) {

            e.printStackTrace();

            return "File upload failed: " + e.getMessage();

        } catch (Exception e) {

            e.printStackTrace();

            return "Something went wrong: " + e.getMessage();
        }
    }
    
    

    public List<FileEntity> getFilesInFolder(Long parentFolderId)
    {
        if(parentFolderId==null)
        {
            return fileRepository.findAll()
                    .stream()
                    .filter(f->f.getParentFolderId()==null)
                    .collect(Collectors.toList());
        }
        else{
            return fileRepository.findAll()
                    .stream()
                    .filter(f->parentFolderId.equals(f.getParentFolderId()))
                    .collect(Collectors.toList());
        }
    }

    public FileEntity getFileById(Long id)
    {
        return fileRepository.findById(id).orElseThrow(()->new RuntimeException("File not found"));
    }

    public void deleteById(Long id)
    {
        fileRepository.deleteById(id);
    }
}






//// Create upload directory
//Path uploadPath = Paths.get(uploadDir);
//
//if (!Files.exists(uploadPath)) {
//  Files.createDirectories(uploadPath);
//}
//
//// Get filename
//String fileName = file.getOriginalFilename();
//
//Path filePath = uploadPath.resolve(fileName);
//
//// Upload file
//Files.copy(
//      file.getInputStream(),
//      filePath,
//      StandardCopyOption.REPLACE_EXISTING
//);
//
//// Save metadata in database
//FileEntity fileEntity = new FileEntity();
//
//fileEntity.setName(fileName);
//fileEntity.setPath(filePath.toString());
//fileEntity.setSize(file.getSize());
//fileEntity.setType("file");
//fileEntity.setParentFolderId(parentFolderId);
//fileEntity.setCreatedAt(LocalDateTime.now());
//
//fileRepository.save(fileEntity);
//
//return "File uploaded Successfully!";


