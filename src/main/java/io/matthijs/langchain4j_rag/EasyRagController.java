package io.matthijs.langchain4j_rag;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
public class EasyRagController {

    @GetMapping("/easyrag")
    public String getEasyRag() {

        String root = System.getProperty("user.dir");
        String filepath = "/src/main/resources/365/";
        String abspath = root + filepath;
        List<Document> documents = FileSystemDocumentLoader.loadDocuments(abspath);

        return "Zoiets";
    }

}
