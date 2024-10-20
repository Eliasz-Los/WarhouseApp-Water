package be.kdg.water.controller.api;

import be.kdg.water.messages.SecuredMessage;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/secured")
public class SecuredController {

    @GetMapping("user")
    @PreAuthorize("hasAuthority('user')")
    public SecuredMessage getSecuredWithUserRole(@AuthenticationPrincipal Jwt token){
        return getInfoFromToken(token, "I'm a user");
    }

    private static SecuredMessage getInfoFromToken(Jwt token, String message){
        return SecuredMessage.builder()
                .subjectid(token.getClaimAsString("sub"))
                .firstName(token.getClaimAsString("given_name"))
                .lastName(token.getClaimAsString("family_name"))
                .email(token.getClaimAsString("email"))
                .message(message)
                .build();

    }
}
