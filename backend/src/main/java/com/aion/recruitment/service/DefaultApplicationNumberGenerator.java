package com.aion.recruitment.service;
import org.springframework.stereotype.Component; import java.time.*;
@Component
public class DefaultApplicationNumberGenerator implements ApplicationNumberGenerator {
 private final Clock clock; public DefaultApplicationNumberGenerator(){this(Clock.systemUTC());} DefaultApplicationNumberGenerator(Clock clock){this.clock=clock;}
 @Override public String generate(Long id){return "AION-%d-%08d".formatted(Year.now(clock).getValue(),id);}
}
