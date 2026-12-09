//package api_gateway.filter;
//
//import org.springframework.cloud.gateway.filter.GatewayFilter;
//import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Component;
//
//import api_gateway.security.JwtUtil;
//
//
//@Component
//public class JwtAuthenticationFilter
//        extends AbstractGatewayFilterFactory<Object> {
//
//    @Override
//    public GatewayFilter apply(Object config) {
//
//        return (exchange, chain) -> {
//
//            String path =
//                    exchange.getRequest().getURI().getPath();
//
//            // Public APIs
//            if(path.contains("/auth/login") ||
//               path.contains("/auth/register")){
//
//                return chain.filter(exchange);
//            }
//
//            // Authorization Header
//            String authHeader =
//                    exchange.getRequest()
//                            .getHeaders()
//                            .getFirst("Authorization");
//
//            if(authHeader == null ||
//                    !authHeader.startsWith("Bearer ")){
//
//                exchange.getResponse()
//                        .setStatusCode(HttpStatus.UNAUTHORIZED);
//
//                return exchange.getResponse().setComplete();
//            }
//
//            String token =
//                    authHeader.substring(7);
//
//            try{
//
//                JwtUtil.validateToken(token);
//
//            }catch (Exception e){
//
//                exchange.getResponse()
//                        .setStatusCode(HttpStatus.UNAUTHORIZED);
//
//                return exchange.getResponse().setComplete();
//            }
//
//            return chain.filter(exchange);
//        };
//    }
//}


package api_gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import api_gateway.security.JwtUtil;


@Component
public class JwtAuthenticationFilter
        extends AbstractGatewayFilterFactory<Object> {

    @Override
    public GatewayFilter apply(Object config) {

        return (exchange, chain) -> {

            String path =
                    exchange.getRequest().getURI().getPath();

            // Public APIs
            if(path.contains("/auth/login") ||
               path.contains("/auth/register")){

                return chain.filter(exchange);
            }

            // Authorization Header
            String authHeader =
                    exchange.getRequest()
                            .getHeaders()
                            .getFirst("Authorization");

            if(authHeader == null ||
                    !authHeader.startsWith("Bearer ")){

                exchange.getResponse()
                        .setStatusCode(HttpStatus.UNAUTHORIZED);

                return exchange.getResponse().setComplete();
            }

            String token =
                    authHeader.substring(7);

            try {

                var claims = JwtUtil.validateToken(token);

                String email = claims.getSubject();

                var request = exchange.getRequest()
                        .mutate()
                        .header("X-User-Email", email)
                        .build();

                return chain.filter(
                        exchange.mutate()
                                .request(request)
                                .build()
                );

            } catch (Exception e) {

                exchange.getResponse()
                        .setStatusCode(HttpStatus.UNAUTHORIZED);

                return exchange.getResponse().setComplete();
            }
        };
    }
}