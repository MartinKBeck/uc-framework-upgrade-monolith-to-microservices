package io.spring;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Provides a custom ObjectMapper for DGS/GraphQL that does not use UNWRAP_ROOT_VALUE. The global
 * Jackson config sets UNWRAP_ROOT_VALUE=true for the REST API (which uses @JsonRootName), but
 * Spring GraphQL's request deserialization breaks with that setting enabled.
 */
@Configuration
public class JacksonConfig {

  @Bean
  @Qualifier("dgsObjectMapper")
  public ObjectMapper dgsObjectMapper() {
    ObjectMapper mapper = new ObjectMapper();
    mapper.configure(DeserializationFeature.UNWRAP_ROOT_VALUE, false);
    return mapper;
  }
}
