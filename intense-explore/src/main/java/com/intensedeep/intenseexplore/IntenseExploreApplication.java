package com.intensedeep.intenseexplore;

import com.intensedeep.intenseexplore.model.Worker;
import com.intensedeep.intenseexplore.repository.WorkerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class IntenseExploreApplication {

	public static void main(String[] args) {
		SpringApplication.run(IntenseExploreApplication.class, args);
	}

    @Bean
    public CommandLineRunner init(WorkerRepository wr) {
        return args -> {
            for(int i = 1; i <= 40; i++) {
                Worker worker = new Worker();
                worker.setName("Worker "+ i);
                worker.setDepartment("Dept "+ (i % 5));
                worker.setSalary(30000 + i * 100);
                wr.save(worker);
            }
        };
    }

}
