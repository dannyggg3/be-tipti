package com.digitalsystemfroup.tipti.utils;

import java.time.LocalDateTime;
import java.time.ZoneId;



public class Utils {

    /**
     * Description: Return Date Time Now 
     * Author: Victor Espinoza de los Monteros
     * Date: 30/04/2022
     * @return
     */
    public static LocalDateTime getDateNow()
    {
         // create a clock
         ZoneId vl_zone = ZoneId.of("America/Guayaquil");
    
         // create an LocalDateTime object using now(zoneId)
         LocalDateTime vl_localTime
         = LocalDateTime.now(vl_zone);

         return vl_localTime;
    }

 
    public static String censorDigits(String vl_card, char character)
    {
        char[] digits = vl_card.toCharArray();
        Integer validator = 0;
        vl_card = "";
        for(int i = 0; i < digits.length; i++) {
            if(i>5 && i<(digits.length-4)){
               if(character == '0'){
                   if(validator < 4){
                       vl_card = vl_card + character;
                   }
                   validator++;
               }else{
                   vl_card = vl_card + character;
               }
            }else{
                vl_card = vl_card + digits[i];
            }
        }
        return vl_card;
    }
    
    /**
     * Description: Temporary password generator
     * Author: Kevin Alexander López Diaz
     * Date: 11/05/2022
     * @return
     */
    public static String getPasswordGenerator() {
        String key = EcConstants.numbers+EcConstants.lowercase+EcConstants.uppercase;
		String pswd = "";
		for (int i = 0; i < 8; i++) {
			pswd+=(key.charAt((int)(Math.random() * key.length())));
		}
		return pswd;
	}

    /**
     * Description: Temporary password generator
     * Author: Kevin Alexander López Diaz
     * Date: 11/05/2022
     * @return
     */
    public static String getTextToEmailPasswordRegenerate(String name, String password) {
		String textToEmail = "¡Hola, "+name+"!,\n\nTu contraseña temporal es:\n\n"+password+"\n\nPor favor, ingresa al siguiente link:\n\n--------------------";
		return textToEmail;
	}


    // verifica si el codigo de barras tiene codigo verificador(codigo ean), caso
	// contrario retorna el codigo tal cual
	public static String controlCodeCalculator(String idItmPs) {

		String f12 = idItmPs.substring(0, (idItmPs.length() - 1));
		int cod = Integer.parseInt(idItmPs.substring((idItmPs.length() - 1)));

		char[] charDigits = f12.toCharArray();
		int[] ean13 = { 1, 3 };
		int sum = 0;
		for (int i = 0; i < charDigits.length; i++) {
			sum += Character.getNumericValue(charDigits[i]) * ean13[i % 2];
		}
		int checksum = 10 - sum % 10;

		if (checksum == 10)
			checksum = 0;

		if (checksum == cod && f12.length() == 12) {
			return f12;
		} else {
			return idItmPs;
		}
	}
}
