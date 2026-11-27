package ec.rmdetalles.materiales.config;
import ec.rmdetalles.materiales.repository.AccesoNegocioRepository;
import ec.rmdetalles.materiales.repository.FrontendNegocioRepository;
import ec.rmdetalles.materiales.repository.NegocioRepository;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.server.resource.web.authentication.BearerTokenAuthenticationFilter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import java.util.List;
@Configuration
public class SecurityConfig {
    @Bean NegocioAuthorizationFilter negocioAuthorizationFilter(AccesoNegocioRepository a, NegocioRepository n, FrontendNegocioRepository f) { return new NegocioAuthorizationFilter(a,n,f); }
    @Bean FilterRegistrationBean<NegocioAuthorizationFilter> disableContainerRegistration(NegocioAuthorizationFilter f) { FilterRegistrationBean<NegocioAuthorizationFilter> b=new FilterRegistrationBean<>(f); b.setEnabled(false); return b; }
    @Bean SecurityFilterChain securityFilterChain(HttpSecurity http, NegocioAuthorizationFilter filter) throws Exception {
        http.csrf(c->c.disable()).cors(Customizer.withDefaults()).authorizeHttpRequests(a->a
            .requestMatchers("/v3/api-docs", "/v3/api-docs/**", "/v3/api-docs.yaml").permitAll().requestMatchers("/actuator/health","/actuator/health/**").permitAll()
            .requestMatchers(HttpMethod.GET,"/api/v1/**").hasAuthority("INVENTARIO_CONSULTAR")
            .requestMatchers("/api/v1/**").hasAuthority("MATERIALES_GESTIONAR")
            .anyRequest().denyAll()).oauth2ResourceServer(o->o.jwt(Customizer.withDefaults()))
            .addFilterAfter(filter,BearerTokenAuthenticationFilter.class); return http.build();
    }
    @Bean CorsConfigurationSource corsConfigurationSource(FrontendNegocioRepository frontends) {
        return request->{String origin=request.getHeader("Origin"); if(origin==null||origin.isBlank()||!frontends.existeOrigenActivo(origin)) return null;
            CorsConfiguration c=new CorsConfiguration(); c.setAllowedOrigins(List.of(origin)); c.setAllowedMethods(List.of("GET","POST","PUT","PATCH","DELETE","OPTIONS"));
            c.setAllowedHeaders(List.of("Authorization","Content-Type","X-Negocio-Codigo")); c.setExposedHeaders(List.of("Location")); c.setAllowCredentials(true); return c;};
    }
}
