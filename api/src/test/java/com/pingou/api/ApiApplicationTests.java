package com.pingou.api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class ApiApplicationTests {

	ApplicationModules modules =ApplicationModules.of(ApiApplication.class);

	@Test
	void verifiesModularStructure(){
		modules.verify();
	}

	@Test
	void createModuleDocumentation(){
		new Documenter((modules))
				.writeDocumentation();
	}

}
