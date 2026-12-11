package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Canal utility crossing","Access coordinator west","Utility works","Planned","PATH-17",LocalDate.now().plusDays(2),"A temporary board blocks one segment of the canal crossing.",1,3));
  repo.insert("2",new DeskRecord.Input("West track renewal diversion","Access coordinator desk","Track renewal","Walking","PATH-18",LocalDate.now().plusDays(6),"Two approach signs displace the walking route; ask the site team to review both junctions.",2,4));
  repo.insert("3",new DeskRecord.Input("Station forecourt route","Access coordinator north","Street works","Verified","PATH-19",LocalDate.now().plusDays(10),"All three sample segments were checked and the temporary path was clear.",0,3));
  repo.insert("4",new DeskRecord.Input("Market footway resurfacing","Access coordinator west","Utility works","Planned","PATH-21",LocalDate.now().plusDays(14),"The crew spotted a pallet at the resurfacing bypass entrance.",1,2));
  repo.insert("5",new DeskRecord.Input("Park tram works approach","Access coordinator desk","Track renewal","Walking","PATH-22",LocalDate.now().plusDays(18),"Two temporary barriers require review before using the approach.",2,3));
  repo.insert("6",new DeskRecord.Input("North corner bypass","Access coordinator north","Street works","Verified","PATH-23",LocalDate.now().plusDays(22),"All four segments were checked and the bypass entry was clear.",0,4));
  }};
 }
}
