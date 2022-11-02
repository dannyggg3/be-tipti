package com.digitalsystemfroup.tipti.security;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.GrantedAuthority;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

public class ECSecurity {

	/**
	 * Description: Generate the access token
	 * Author: Victor Espinoza de los Monteros
	 * Date: 21/04/2022
	 * @param ae_userName
	 * @return
	 */
    public String getToken(String ae_userName) {
		JWTAuthorizationFilter jwt = new JWTAuthorizationFilter();
		String secretKey = jwt.vg_key;
		List<GrantedAuthority> grantedAuthorities = AuthorityUtils
				.commaSeparatedStringToAuthorityList("ROLE_USER");
		
		//(60 * 1000 * 60)  Expira en 60 Min => 60 * 1000 * min
		String token = Jwts
				.builder()
				.setId("softtekJWT")
				.setSubject(ae_userName)
				.claim("authorities",
						grantedAuthorities.stream()
								.map(GrantedAuthority::getAuthority)
								.collect(Collectors.toList()))
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + (60 * 60 * 24 * 1000)))  
				.signWith(SignatureAlgorithm.HS512,
						secretKey.getBytes()).compact();

		return token;//"Bearer " + token;
	}

}
