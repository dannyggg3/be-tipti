package com.digitalsystemfroup.tipti.utils;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class Cifrador {

	private final String characterEncoding = "UTF-8";
	private final String cipherTransformation = "AES/CBC/PKCS5Padding";
	private final String aesEncryptionAlgorithm = "AES";
	public static String strLlaveCifrado="appinventario@soft";

	public String encriptar(String inStrCadena, String inStrLlaveCifrado) {
	    byte[] plainTextbytes;
		byte[] keyBytes;
		try {
			plainTextbytes = inStrCadena.getBytes(characterEncoding);
			keyBytes = getKeyBytes(inStrLlaveCifrado);
			return Base64.getEncoder().encodeToString(encrypt(plainTextbytes, keyBytes, keyBytes));
		} catch (InvalidKeyException e) {
			e.printStackTrace();
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		} catch (NoSuchPaddingException e) {
			e.printStackTrace();
		} catch (InvalidAlgorithmParameterException e) {
			e.printStackTrace();
		} catch (IllegalBlockSizeException e) {
			e.printStackTrace();
		} catch (BadPaddingException e) {
			e.printStackTrace();
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		return inStrLlaveCifrado;
	}

	public String desencriptar(String inStrCadenaEncriptada, String inStrLlaveCifrado){
	    byte[] cipheredBytes = Base64.getDecoder().decode(inStrCadenaEncriptada);
	    byte[] keyBytes;
		try {
			keyBytes = getKeyBytes(inStrLlaveCifrado);
			return new String(decrypt(cipheredBytes, keyBytes, keyBytes), characterEncoding);
		} catch (InvalidKeyException | UnsupportedEncodingException | NoSuchAlgorithmException | NoSuchPaddingException
				| InvalidAlgorithmParameterException | IllegalBlockSizeException | BadPaddingException e) {
			e.printStackTrace();
		}
		return inStrLlaveCifrado;
	}

	public  byte[] decrypt(byte[] cipherText, byte[] key, byte [] initialVector) 
			throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, 
			InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
	    Cipher cipher = Cipher.getInstance(cipherTransformation);
	    SecretKeySpec secretKeySpecy = new SecretKeySpec(key, aesEncryptionAlgorithm);
	    IvParameterSpec ivParameterSpec = new IvParameterSpec(initialVector);
	    cipher.init(Cipher.DECRYPT_MODE, secretKeySpecy, ivParameterSpec);
	    cipherText = cipher.doFinal(cipherText);
	    return cipherText;
	}

	public byte[] encrypt(byte[] plainText, byte[] key, byte [] initialVector) 
			throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, 
			InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException{
	    Cipher cipher = Cipher.getInstance(cipherTransformation);
	    SecretKeySpec secretKeySpec = new SecretKeySpec(key, aesEncryptionAlgorithm);
	    IvParameterSpec ivParameterSpec = new IvParameterSpec(initialVector);
	    cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec, ivParameterSpec);
	    plainText = cipher.doFinal(plainText);
	    return plainText;
	}

	private byte[] getKeyBytes(String key) throws UnsupportedEncodingException{
	    byte[] keyBytes= new byte[16];
	    byte[] parameterKeyBytes= key.getBytes(characterEncoding);
	    System.arraycopy(parameterKeyBytes, 0, keyBytes, 0, Math.min(parameterKeyBytes.length, keyBytes.length));
	    return keyBytes;
	}

	public static void main(String args[]) { 
		Cifrador objObjeto=new   Cifrador();
		//String enc2 = objObjeto.encriptar("OC-MASTERKEY", "12345");
		String enc = "";
		String des = "";
		enc = objObjeto.encriptar("User0281", strLlaveCifrado);
		des = objObjeto.desencriptar("07OzHjWncjubHoh3kqtENg==", strLlaveCifrado);
		System.out.println(enc); 
		System.out.println("des:"+des); 
	  }

	
}
