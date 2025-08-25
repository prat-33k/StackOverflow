package org.example.services;

import org.example.models.Answer;
import org.example.models.Tag;
import org.example.models.User;

import java.util.HashMap;
import java.util.Map;

public class TagService {
    private final Map<String, Tag> tags = new HashMap<>();
    public Tag addTag(String id, String name) {
        Tag tag = new Tag(id, name);
        tags.put(id, tag);
        return tag;
    }

}
