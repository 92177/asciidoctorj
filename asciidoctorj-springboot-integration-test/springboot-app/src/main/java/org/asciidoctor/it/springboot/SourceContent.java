package org.asciidoctor.it.springboot;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class SourceContent {

    /**
     * Base64 encoded
     */
    @NotNull
    @Size(max = 512_000, message = "Input data must not exceed 512KB")
    private String data;


    public void setData(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }
}
