package com.knowledgeflow.usermanagement.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.knowledgeflow.common.dto.UserContext;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class GatewayProtectionFilter extends OncePerRequestFilter{
	@Value("${internal.secret-key}")
    private String internalSecret;
	private final RouteValidator routeValidator;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		if (routeValidator.isPublic(request.getServletPath())) {
			filterChain.doFilter(request, response);
		    return ;
		}
		String gatewayHeader =
                request.getHeader("X-Gateway-Auth");

        if (!internalSecret.equals(gatewayHeader)) {
            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Direct access forbidden");
            return;
        }
        UserContext userContext = new UserContext(
                request.getHeader("X-User-Id"),
                request.getHeader("X-Username"),
                request.getHeader("X-Firstname")
        );
        request.setAttribute("USER_CONTEXT", userContext);

        filterChain.doFilter(request, response);
    }


}
