package com.project.managementedc.util;

import java.util.Base64;


import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class SignatureValidator {
    private static final String SECRET_SUFFIX = "EDCmgmt2025!.?";

    public static boolean isValid(String signature, String terminalId, String dateTime) {
        if (signature == null || terminalId == null || dateTime == null)
            return false;
        try {
            String key = dateTime + "|" + SECRET_SUFFIX;
            Mac mac = Mac.getInstance(signature);
            SecretKeySpec secretKey = new SecretKeySpec(key.getBytes("UTF-8"), signature);
            mac.init(secretKey);
            byte[] raw = mac.doFinal(terminalId.getBytes("UTF-8"));
            String expected = Base64.getEncoder().encodeToString(raw);
            System.out.println(expected);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
