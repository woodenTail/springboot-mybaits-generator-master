package com;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

/**
 * <p>
 * MD5加密工具类
 * </p>
 * 
 * @author jingtian
 *
 */
public class MD5 {
    private static final Logger logger = LoggerFactory.getLogger("ssoLogin");
    private static final String ALGORITHM = "MD5";

    /**
     * @Description 字符串加密为MD5 中文加密一致通用,必须转码处理： plainText.getBytes("UTF-8")
     * @param plainText 需要加密的字符串
     * @return
     */
    public static String toMD5(String plainText) {
        return md5String(plainText.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * MD5 参数签名生成算法
     * 
     * @param params 请求参数集，所有参数必须已转换为字符串类型
     * @param secret 签名密钥
     * @return 签名
     */
    public static String getSignature(HashMap<String, String> params, String secret) {
        Map<String, String> sortedParams = new TreeMap<>(params);
        Set<Entry<String, String>> entrys = sortedParams.entrySet();
        StringBuilder basestring = new StringBuilder();
        for (Entry<String, String> param : entrys) {
            basestring.append(param.getKey()).append("=").append(param.getValue());
        }
        return getSignature(basestring.toString(), secret);
    }

    /**
     * MD5 参数签名生成算法
     * 
     * @param sigstr 签名字符串
     * @param secret 签名密钥
     * @return 签名
     */
    public static String getSignature(String sigstr, String secret) {
        String basestring = sigstr + "#" + toMD5(secret);
        return toMD5(basestring);
    }

    public static byte[] md5Raw(byte[] data) {
        byte[] md5buf = null;
        try {
            MessageDigest md5 = MessageDigest.getInstance(ALGORITHM);
            md5buf = md5.digest(data);
        } catch (Exception e) {
            logger.error("[MD5-md5Raw] md5Raw error.", e);
        }
        return md5buf;
    }

    public static String md5String(byte[] data) {
        StringBuilder md5Str = new StringBuilder();
        try {
            MessageDigest md5 = MessageDigest.getInstance(ALGORITHM);
            byte[] buf = md5.digest(data);
            for (byte aBuf : buf) {
                md5Str.append(Byte2Hex.byte2Hex(aBuf));
            }
        } catch (Exception e) {
            logger.error("[MD5-md5String] md5String error.", e);
            return null;
        }
        return md5Str.toString();
    }

    public static void main(String[] args) {
        System.err.println(toMD5("admin123"));
        System.err.println(toMD5("qaz*963."));
    }
}
