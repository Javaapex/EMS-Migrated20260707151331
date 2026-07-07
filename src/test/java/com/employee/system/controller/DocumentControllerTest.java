package com.employee.system.controller;

import com.employee.system.dto.DocumentDTO;
import com.employee.system.service.DocumentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DocumentControllerTest {

    @Mock
    private DocumentService documentService;

    @InjectMocks
    private DocumentController documentController;

    @BeforeEach
    void setup() {
        documentController = new DocumentController(documentService);
    }

    @Test
    void uploadDocument_Returns201WithDocumentDTO() throws IOException {
        // Arrange
        MultipartFile file = new MultipartFile() {
            @Override
            public String getName() {
                return "file";
            }

            @Override
            public String getOriginalFilename() {
                return "file.pdf";
            }

            @Override
            public String getContentType() {
                return MediaType.APPLICATION_PDF_VALUE;
            }

            @Override
            public boolean isEmpty() {
                return false;
            }

            @Override
            public long getSize() {
                return 1024;
            }

            @Override
            public byte[] getBytes() throws IOException {
                return new byte[0];
            }

            @Override
            public InputStream getInputStream() throws IOException {
                return null;
            }

            @Override
            public void transferTo(OutputStream outputStream) throws IOException, IllegalStateException {
            }
        };
        when(documentService.uploadDocument(any(), anyLong(), anyString())).thenReturn(new DocumentDTO());
        // Act
        ResponseEntity<DocumentDTO> response = documentController.upload(file, 1L, "docType");
        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(201);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    void uploadDocument_ThrowsIOException() {
        // Arrange
        MultipartFile file = new MultipartFile() {
            @Override
            public String getName() {
                return "file";
            }

            @Override
            public String getOriginalFilename() {
                return "file.pdf";
            }

            @Override
            public String getContentType() {
                return MediaType.APPLICATION_PDF_VALUE;
            }

            @Override
            public boolean isEmpty() {
                return false;
            }

            @Override
            public long getSize() {
                return 1024;
            }

            @Override
            public byte[] getBytes() throws IOException {
                return new byte[0];
            }

            @Override
            public InputStream getInputStream() throws IOException {
                return null;
            }

            @Override
            public void transferTo(OutputStream outputStream) throws IOException, IllegalStateException {
            }
        };
        when(documentService.uploadDocument(any(), anyLong(), anyString())).thenThrow(IOException.class);
        // Act and Assert
        assertThatThrownBy(() -> documentController.upload(file, 1L, "docType")).isInstanceOf(IOException.class);
    }

    @Test
    void listByEmployee_Returns200WithDocumentDTOList() {
        // Arrange
        when(documentService.listByEmployee(anyLong())).thenReturn(List.of(new DocumentDTO()));
        // Act
        ResponseEntity<List<DocumentDTO>> response = documentController.listByEmployee(1L);
        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    void listByEmployee_ReturnsEmptyList() {
        // Arrange
        when(documentService.listByEmployee(anyLong())).thenReturn(List.of());
        // Act
        ResponseEntity<List<DocumentDTO>> response = documentController.listByEmployee(1L);
        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).isEmpty();
    }

    @Test
    void downloadDocument_Returns200WithResource() throws MalformedURLException {
        // Arrange
        Resource resource = new Resource() {
            @Override
            public String getFilename() {
                return "file.pdf";
            }

            @Override
            public String getContentType() {
                return MediaType.APPLICATION_PDF_VALUE;
            }

            @Override
            public InputStream getInputStream() throws IOException {
                return null;
            }

            @Override
            public long contentLength() {
                return 1024;
            }

            @Override
            public boolean exists() {
                return true;
            }

            @Override
            public boolean isOpen() {
                return false;
            }

            @Override
            public void close() throws IOException {
            }
        };
        when(documentService.downloadDocument(anyLong())).thenReturn(resource);
        // Act
        ResponseEntity<Resource> response = documentController.download(1L);
        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    void downloadDocument_Returns404() {
        // Arrange
        when(documentService.downloadDocument(anyLong())).thenThrow(MalformedURLException.class);
        // Act and Assert
        assertThatThrownBy(() -> documentController.download(1L)).isInstanceOf(MalformedURLException.class);
    }

    @Test
    void deleteDocument_Returns204() {
        // Act
        ResponseEntity<Void> response = documentController.delete(1L);
        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(204);
    }

    @Test
    void deleteDocument_ThrowsIOException() {
        // Arrange
        when(documentService.deleteDocument(anyLong())).thenThrow(IOException.class);
        // Act and Assert
        assertThatThrownBy(() -> documentController.delete(1L)).isInstanceOf(IOException.class);
    }
}