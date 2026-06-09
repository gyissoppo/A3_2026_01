package com.securecode.engine;

import java.util.Map;

public class InferenceEngine {

    public void analisar(
            Map<String,String> log) {

        if("ADMIN".equals(
                log.get("USER_ROLE"))) {

            System.out.println(
                    "[CRITICA] ADMIN_ACCESS -> REJEITAR"
            );
        }
    }
}