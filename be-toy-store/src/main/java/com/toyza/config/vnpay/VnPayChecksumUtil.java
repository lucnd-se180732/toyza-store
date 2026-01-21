package com.toyza.config.vnpay;

import com.toyza.config.vnpay.VnPayProperties;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

public class VnPayChecksumUtil {

    public static boolean verify(Map<String, String> params, VnPayProperties props) {
        String secureHash = params.get("vnp_SecureHash");
        if (secureHash == null) return false;

        // Remove hash fields
        Map<String, String> filtered = new HashMap<>(params);
        filtered.remove("vnp_SecureHash");
        filtered.remove("vnp_SecureHashType");

        // Sort keys
        List<String> keys = new ArrayList<>(filtered.keySet());
        Collections.sort(keys);

        StringBuilder hashData = new StringBuilder();
        for (String key : keys) {
            String value = filtered.get(key);
            if (value != null && !value.isEmpty()) {
                hashData.append(key).append('=').append(value).append('&');
            }
        }
        hashData.setLength(hashData.length() - 1);

        String calculatedHash = sha512(props.getHashSecret() + hashData);
        return secureHash.equalsIgnoreCase(calculatedHash);
    }

    private static String sha512(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            byte[] bytes = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("VNPAY checksum error");
        }
    }
}
