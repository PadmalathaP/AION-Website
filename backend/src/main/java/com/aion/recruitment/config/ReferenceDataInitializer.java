package com.aion.recruitment.config;
import com.aion.recruitment.domain.Program; import com.aion.recruitment.repository.ProgramRepository; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.*;
@Configuration
public class ReferenceDataInitializer {
 @Bean CommandLineRunner initializeRecruitmentPrograms(ProgramRepository repository){return args->{if(repository.count()==0)repository.save(new Program("SOFTWARE_DEV","Software Developer"));};}
}
