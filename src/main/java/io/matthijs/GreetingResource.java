package io.matthijs;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

import java.util.List;

@Path("/hello")
public class GreetingResource {

    @Inject
    Assistant assistant;

    @GET
    public String hello() {
        return assistant.ask("How do I make a bread?");
    }

//    https://docs.langchain4j.dev/tutorials/rag/

    @Path("/ingestion")
    @GET
    public String ingestion() {
        String root = System.getProperty("user.dir");
//        String filepath = "/src/main/resources/365/";
        String filepath = "/docs/";
        String abspath = root + filepath;
        List<Document> documents = FileSystemDocumentLoader.loadDocuments(abspath);

        InMemoryEmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();
        EmbeddingStoreIngestor.ingest(documents, embeddingStore);

        return embeddingStore.serializeToJson();
    }

    @Path("/retriever")
    @GET
    public String retriever() {

        return "retrieved";
    }


}
