package net.ds.football.common.utils;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.Key;

/**
 * AES256Util은 양방향 암호화 알고리즘인 AES256 암호화를 지원하는 클래스 입니다.
 *
 * @author Jeongho Baek
 * @version 1.0 2016.11.19
 */
public class AES256Util {
    private static final Logger logger = LoggerFactory.getLogger(AES256Util.class);
    private static String iv;
    private static Key keySpec;

    /**
     * 16자리이상의 키값을 입력하여 객체를 생성한다.
     *
     * @param key 암/복호화를 위한 키값
     * @throws UnsupportedEncodingException 키값의 길이가 16이하일 경우 발생
     */
    static {
        try {
            String key = "ecowreath_flowershop_encoding_key";
            iv = key.substring(0, 16);
            byte[] keyBytes = new byte[16];
            byte[] b = key.getBytes("UTF-8");
            int len = b.length;
            if (len > keyBytes.length) {
                len = keyBytes.length;
            }
            System.arraycopy(b, 0, keyBytes, 0, len);
            SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, "AES");
            keySpec = secretKeySpec;
        } catch (UnsupportedEncodingException uee) {
            logger.error(uee.getMessage(), uee);
        }
    }

    /**
     * AES256 으로 암호화 한다.
     *
     * @param str 암호화할 문자열
     * @return
     * @throws GeneralSecurityException
     * @throws UnsupportedEncodingException
     */
    public static String encrypt(String str) {

        String enStr = "";
        try {
            Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
            c.init(Cipher.ENCRYPT_MODE, keySpec, new IvParameterSpec(iv.getBytes()));
            byte[] encrypted = c.doFinal(str.getBytes("UTF-8"));
            enStr = new String(Base64.encodeBase64(encrypted));
        } catch (GeneralSecurityException | UnsupportedEncodingException e) {
            logger.error(e.getMessage(), e);
        }
        return enStr;
    }

    /**
     * AES256으로 암호화된 txt 를 복호화한다.
     *
     * @param str 복호화할 문자열
     * @return
     * @throws GeneralSecurityException
     * @throws UnsupportedEncodingException
     */
    public static String decrypt(String str) {
        String deStr = "";
        try {
            Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
            c.init(Cipher.DECRYPT_MODE, keySpec, new IvParameterSpec(iv.getBytes()));
            byte[] byteStr = Base64.decodeBase64(str.getBytes());
            deStr = new String(c.doFinal(byteStr), "UTF-8");
        } catch (GeneralSecurityException | UnsupportedEncodingException e) {
            logger.error(e.getMessage(), e);
        }

        return deStr;
    }

    /**
     * 외부 스펙을 통한 AES 암호화
     *
     * @param str         암호화할 문자열
     * @param externalKey 암호화키(외부 파라미터)
     * @return
     * @throws GeneralSecurityException
     * @throws UnsupportedEncodingException
     */
    public static String encrypt(String str, String externalKey) {

        String enStr = "";
        String externalIv = "";
        Key externalKeySpec = null;

        try {
            externalIv = externalKey.substring(0, 16);

            byte[] keyBytes = externalKey.getBytes("UTF-8");
            byte[] ivBytes = externalIv.getBytes("UTF-8");

            SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, "AES");

            externalKeySpec = secretKeySpec;

            Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
            c.init(Cipher.ENCRYPT_MODE, externalKeySpec, new IvParameterSpec(ivBytes));
            byte[] encrypted = c.doFinal(str.getBytes("UTF-8"));
            enStr = new String(Base64.encodeBase64(encrypted));

        } catch (Exception e) {
            logger.info("외부키 암호화 실패");
            logger.error(e.getMessage(), e);
        }

        return enStr;
    }

    /**
     * 외부 스펙을 통한 AES 복호화
     *
     * @param str         복호화 문자열
     * @param externalKey 복호화키(외부 파라미터)
     * @return
     * @throws GeneralSecurityException
     * @throws UnsupportedEncodingException
     */
    public static String decrypt(String str, String externalKey) {

        String deStr = "";
        String externalIv = "";
        Key externalKeySpec = null;

        try {
            externalIv = externalKey.substring(0, 16);

            byte[] keyBytes = externalKey.getBytes("UTF-8");
            byte[] ivBytes = externalIv.getBytes("UTF-8");

            SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, "AES");

            externalKeySpec = secretKeySpec;

            Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
            c.init(Cipher.DECRYPT_MODE, externalKeySpec, new IvParameterSpec(ivBytes));
            byte[] byteStr = Base64.decodeBase64(str.getBytes());
            deStr = new String(c.doFinal(byteStr), "UTF-8");
        } catch (GeneralSecurityException | UnsupportedEncodingException e) {
            logger.info("외부키 복호화 실패");
            logger.error(e.getMessage(), e);
        }

        return deStr;
    }

}