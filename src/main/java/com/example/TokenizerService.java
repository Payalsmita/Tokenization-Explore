package com.example;

import com.knuddels.jtokkit.Encodings;
import com.knuddels.jtokkit.api.Encoding;
import com.knuddels.jtokkit.api.EncodingType;

import java.util.List;

public class TokenizerService {

    private Encoding encoding;

    public TokenizerService() {
        encoding = Encodings.newDefaultEncodingRegistry()
                .getEncoding(EncodingType.CL100K_BASE);
    }

    public List<Integer> tokenize(String text) {
        return encoding.encode(text);
    }
}
