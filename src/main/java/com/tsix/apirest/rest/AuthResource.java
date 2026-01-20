package com.tsix.apirest.rest;

import com.tsix.apirest.dto.req.CandidateAuthReq;
import com.tsix.apirest.dto.res.LoginAndResponse;
import com.tsix.apirest.service.EnterpriseService;
import com.tsix.apirest.service.TestAuthService;
import jakarta.inject.Inject;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;

@Path("/auth")
public class AuthResource {
    @Inject
    private EnterpriseService service ;
    @Inject
    private TestAuthService authService ;
    @POST
    @Produces("application/json")
    public Response login(LoginAndResponse request , @Context HttpServletResponse response){
            String token = service.authManager(request) ;
            Cookie cookie = new Cookie("test_token" , token) ;
            cookie.setPath("/");
            cookie.setMaxAge(24*60*60);
            response.addCookie(cookie);
            return Response
                    .ok()
                    .build() ;

    }

    @POST
    @Path("/candidate")
    @Produces("application/json")
    public Response loginCandidate(CandidateAuthReq request , @Context HttpServletResponse response){
        String token = authService.authManager(request) ;
        Cookie cookie = new Cookie("test_token" , token) ;
        cookie.setPath("/");
        cookie.setMaxAge(24*60*60);
        response.addCookie(cookie);
        return Response
                .ok()
                .build() ;

    }
}
