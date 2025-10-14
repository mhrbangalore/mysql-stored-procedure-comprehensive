package com.mohan.mysql_stored_procedure_practice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MysqlStoredProcedurePracticeApplication implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(MysqlStoredProcedurePracticeApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(MysqlStoredProcedurePracticeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		log.info("From inside application command line runner....");
	}
}
