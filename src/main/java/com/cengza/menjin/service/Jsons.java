package com.cengza.menjin.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class Jsons {
    private static final ObjectMapper M = new ObjectMapper().registerModule(new JavaTimeModule());
    public static String write(Object o){
        try { return M.writeValueAsString(o);} catch (Exception e){ throw new RuntimeException(e); }
    }
    public static <T> T read(String s, Class<T> c){
        try { return M.readValue(s, c);} catch (Exception e){ throw new RuntimeException(e); }
    }
}
