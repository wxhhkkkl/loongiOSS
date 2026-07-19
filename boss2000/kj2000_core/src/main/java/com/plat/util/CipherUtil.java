package com.plat.util;


import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.KeySpec;
import java.util.Date;

import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.DESedeKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.apache.shiro.crypto.hash.Md5Hash;
import org.apache.shiro.util.ByteSource;
import org.springframework.stereotype.Component;


/**
 * 标准BASE64加密
 * 自定义私钥BASE64加密
 * 2013-04-27 新增md5加密方法
 * @author Juqifei
 *
 */
@Component
public class CipherUtil {
	public static final String DESEDE_ENCRYPTION_SCHEME = "DESede";
	public static final String DES_ENCRYPTION_SCHEME = "DES";
	//这是一个相当长的字符串用于加密，可以自定义，不少于24个字符，^_^
	public static final String DEFAULT_ENCRYPTION_KEY = "147abc encrypt key for kangjia";
// "This is a fairly long phrase used to encrypt";
	//"This is a fairly xxx phrase used to encrypt xxx";
	private KeySpec keySpec;
	private SecretKeyFactory keyFactory;
	private Cipher cipher;
	private static final String UNICODE_FORMAT = "UTF-8";

	
	
	public CipherUtil(String encryptionScheme) throws EncryptionException {
		this(encryptionScheme, DEFAULT_ENCRYPTION_KEY);
	}

	public CipherUtil() throws EncryptionException {
		this(DES_ENCRYPTION_SCHEME);
	}

	public CipherUtil(String encryptionScheme, String encryptionKey)
			throws EncryptionException {

		if (encryptionKey == null)
			throw new IllegalArgumentException("encryption key was null");
		if (encryptionKey.trim().length() < 24)
			throw new IllegalArgumentException(
					"encryption key was less than 24 characters");

		try {
			byte[] keyAsBytes = encryptionKey.getBytes(UNICODE_FORMAT);

			if (encryptionScheme.equals(DESEDE_ENCRYPTION_SCHEME)) {
				keySpec = new DESedeKeySpec(keyAsBytes);
			} else if (encryptionScheme.equals(DES_ENCRYPTION_SCHEME)) {
				keySpec = new DESKeySpec(keyAsBytes);
			} else {
				throw new IllegalArgumentException(
						"Encryption scheme not supported: " + encryptionScheme);
			}

			keyFactory = SecretKeyFactory.getInstance(encryptionScheme);
			cipher = Cipher.getInstance(encryptionScheme);

		} catch (InvalidKeyException e) {
			throw new EncryptionException(e);
		} catch (UnsupportedEncodingException e) {
			throw new EncryptionException(e);
		} catch (NoSuchAlgorithmException e) {
			throw new EncryptionException(e);
		} catch (NoSuchPaddingException e) {
			throw new EncryptionException(e);
		}

	}

	/**
	 * 非标准BASE64加密，自定义了私钥
	 * @param unencryptedString
	 * @return
	 * @throws EncryptionException
	 */
	public String encrypt(String unencryptedString) throws EncryptionException {
		if (unencryptedString == null || unencryptedString.trim().length() == 0)
			throw new IllegalArgumentException(
					"unencrypted string was null or empty");
		try {
			SecretKey key = keyFactory.generateSecret(keySpec);
			cipher.init(Cipher.ENCRYPT_MODE, key);
			byte[] cleartext = unencryptedString.getBytes();
			byte[] ciphertext = cipher.doFinal(cleartext);
			return new String(Base64.encodeBase64(ciphertext));
		} catch (Exception e) {
			throw new EncryptionException(e);
		}
	}
	
    /**
     * 根据自定义的私钥解密
     * @param encryptedString
     * @return
     * @throws EncryptionException
     */
	public String decrypt(String encryptedString) throws EncryptionException {
		if (encryptedString == null || encryptedString.trim().length() <= 0)
			throw new IllegalArgumentException(
					"encrypted string was null or empty");
		try {
			SecretKey key = keyFactory.generateSecret(keySpec);
			cipher.init(Cipher.DECRYPT_MODE, key);
			byte[] cleartext = Base64.decodeBase64(encryptedString.getBytes());
			byte[] ciphertext = cipher.doFinal(cleartext);
			return new String(ciphertext);
		} catch (Exception e) {
			throw new EncryptionException(e);
		}
	}
	
	/**
	 * 标准BASE64加密
	 * 
	 * @param key
	 * @return
	 * @throws Exception
	 */
	public static String encryptBASE64(byte[] key) throws Exception {
		return new String(Base64.encodeBase64(key));
	}

	/**
	 * 标准BASE64解密
	 * 
	 * @param key
	 * @return
	 * @throws Exception
	 */
	public static byte[] decryptBASE64(String key) throws Exception {
		return Base64.decodeBase64(key.getBytes());
	}
	
	/**
	 * MD5加密
	 * @param str
	 * @return
	 * @throws NoSuchAlgorithmException
	 */
	public static String md5(String str) throws NoSuchAlgorithmException {
		 
		MessageDigest md = MessageDigest.getInstance("MD5");
		byte[] b = md.digest(str.getBytes());
		int i;
		StringBuffer buf = new StringBuffer("");
		for (int offset = 0; offset < b.length; offset++) {
			i = b[offset];
			if (i < 0)
				i += 256;
			if (i < 16)
				buf.append("0");
			buf.append(Integer.toHexString(i));
		}
		return buf.toString();
	}
	
	/**
	 *   shiro
	 * @param unencryptedString
	 * @return
	 * @throws EncryptionException
	 */
	public String encryptMd5Hash(String p,String u) throws EncryptionException {
		if (p == null || p.trim().length() == 0)
			throw new IllegalArgumentException(
					"unencrypted string was null or empty");
		try {
			return new Md5Hash(p,ByteSource.Util.bytes(u+"salt")).toHex();
		} catch (Exception e) {
			throw new EncryptionException(e);
		}
	}
	
	
	
	/**
	 * 判断一个字节数组是否是UTF-8编码
	 * 结果仅作参考
	 * @param b
	 * @return
	 */
	public static boolean isValidUtf8(byte[] b) {

		int lLen = b.length;

		for (int i = 0; i < lLen; ) {

			byte lByte = b[i++];// to fast operation, ++ now, ready for the
								// following for(;;)

			if (lByte >= 0)
				continue;// >=0 is normal ascii

			if (lByte < (byte) 0xc0 || lByte > (byte) 0xfd)
				return false;

			int lCount = lByte > (byte) 0xfc ? 5 : lByte > (byte) 0xf8 ? 4

			: lByte > (byte) 0xf0 ? 3 : lByte > (byte) 0xe0 ? 2 : 1;

			if (i + lCount > lLen)
				return false;

			for (int j = 0; j < lCount; ++j, ++i)
				if (b[i] >= (byte) 0xc0)
					return false;

		}

		return true;

	}
	
	public static class EncryptionException extends Exception {
		/**
		 * 
		 */
		private static final long serialVersionUID = 4789917761554706455L;

		public EncryptionException(Throwable t) {
			super(t);
		}
	}
	
	public static void main(String [] arg) throws Exception{
		CipherUtil cu = new CipherUtil();
//		System.out.println(cu.encrypt("2056638167340351"));
//		System.out.println(cu.decrypt(cu.encrypt("2056638167340351")));
		System.out.println(cu.encryptMd5Hash("123456", "hanwangping"));
//		 CipherUtil.md5(username + "#" + platUser.getPassword() + "#"+ timestamp);
		
		
//		Date d = new Date(1624005754808L);
//		long l = d.getTime();
//		System.out.println(l);
//		System.out.println(DateUtil.format(d));
//		System.out.println(md5("zngtest#593c1c000490cddf0cdff4c852175114#1631254057387"));
//		System.out.println(md5("kangjiakeji1627452602"));
	}


	
	
	
}
