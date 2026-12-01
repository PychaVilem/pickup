package cz.esnhk.pickup.dev;

import cz.esnhk.pickup.common.Location;
import cz.esnhk.pickup.common.LocationRepository;
import cz.esnhk.pickup.common.Region;
import cz.esnhk.pickup.member.Availability;
import cz.esnhk.pickup.member.AvailabilityRepository;
import cz.esnhk.pickup.member.Member;
import cz.esnhk.pickup.member.MemberRepository;
import cz.esnhk.pickup.student.Student;
import cz.esnhk.pickup.student.StudentRepository;
import cz.esnhk.pickup.student.StudentStatus;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {

    private final LocationRepository locationRepository;
    private final MemberRepository memberRepository;
    private final AvailabilityRepository availabilityRepository;
    private final StudentRepository studentRepository;

    public DataSeeder(LocationRepository locationRepository,MemberRepository memberRepository,AvailabilityRepository availabilityRepository,StudentRepository studentRepository)
    {
    this.locationRepository = locationRepository;
    this.memberRepository = memberRepository;
    this.availabilityRepository = availabilityRepository;
    this.studentRepository = studentRepository;

    }

    @Override
    public void run(String... args) {
        if (locationRepository.count() > 0) return;
        if (memberRepository.count() > 0) return;
        if (availabilityRepository.count() > 0) return;
        if (studentRepository.count() > 0) return;

        Location airport = locationRepository.save(new Location("Letiste Vaclava Havla","Avaticka", "praha","Meeting point on Terminal 1", Region.PRAHA));
        Location mainStationPrague = locationRepository.save(new Location("Main Station Praue","Na hlavaku","praha","Meeting point is in front of CD counter, B2",Region.PRAHA));
        Location mainTrainStationHradec = locationRepository.save(new Location("Main Train station HK","Riegrovo nám","Hradec Kralove","Meeting point is in front of the Station",Region.HRADECKRALOVE));
        Location palachovyDormetories = locationRepository.save(new Location("Palachovy Dormetories","Palachova 1229","Hradec Kralove","Meeting point is behind the reception",Region.HRADECKRALOVE));

        Member pavelNovak = memberRepository.save(new Member("Pavel","Novak","longterm",true,4,"pavel@email.cz","4681489155","142524152514525",8));
        availabilityRepository.save(new Availability(pavelNovak,
                LocalDateTime.of(2026, 9, 14, 8, 0),
                LocalDateTime.of(2026, 9, 14, 18, 0), "gimme my buddies"));
        availabilityRepository.save(new Availability(pavelNovak,
                LocalDateTime.of(2026, 9, 15, 7, 0),
                LocalDateTime.of(2026, 9, 15, 20, 0), "gimme my buddies"));

        Member adamSovacek = memberRepository.save(new Member("Adam","Sovacek","novacek",true,0,"adam@email.cz","468148555","14252323314525",8));
        availabilityRepository.save(new Availability(adamSovacek,
                LocalDateTime.of(2026, 9, 15, 7, 0),
                LocalDateTime.of(2026, 9, 15, 20, 0), ""));
        availabilityRepository.save(new Availability(adamSovacek,
                LocalDateTime.of(2026, 9, 18, 7, 0),
                LocalDateTime.of(2026, 9, 18, 20, 0), ""));
        availabilityRepository.save(new Availability(adamSovacek,
                LocalDateTime.of(2026, 9, 19, 7, 0),
                LocalDateTime.of(2026, 9, 19, 20, 0), ""));
        availabilityRepository.save(new Availability(adamSovacek,
                LocalDateTime.of(2026, 9, 20, 7, 0),
                LocalDateTime.of(2026, 9, 20, 20, 0), ""));

        Member milanSahur = memberRepository.save(new Member("Milan","Sahur","longterm",true,8,"sahur@email.cz","4681489155","142524152514525",8));
        availabilityRepository.save(new Availability(milanSahur,
                LocalDateTime.of(2026, 9, 16, 9, 0),
                LocalDateTime.of(2026, 9, 16, 12, 0), ""));
        availabilityRepository.save(new Availability(milanSahur,
                LocalDateTime.of(2026, 9, 17, 6, 0),
                LocalDateTime.of(2026, 9, 17, 20, 0), ""));
        availabilityRepository.save(new Availability(milanSahur,
                LocalDateTime.of(2026, 9, 18, 7, 0),
                LocalDateTime.of(2026, 9, 18, 20, 0), ""));

        Member annaValentova = memberRepository.save(new Member("Anna","Valentova","longterm",true,5,"anval@email.cz","4681489155","142524152514525",8));
        availabilityRepository.save(new Availability(annaValentova,
                LocalDateTime.of(2026, 9, 10, 7, 0),
                LocalDateTime.of(2026, 9, 10, 20, 0), ""));
        availabilityRepository.save(new Availability(annaValentova,
                LocalDateTime.of(2026, 9, 11, 7, 0),
                LocalDateTime.of(2026, 9, 11, 20, 0), ""));
        availabilityRepository.save(new Availability(annaValentova,
                LocalDateTime.of(2026, 9, 12, 7, 0),
                LocalDateTime.of(2026, 9, 12, 20, 0), ""));

        Member martinPospisil = memberRepository.save(new Member("Martin","Pospisil","novacek",true,0,"pospisil1@email.cz","4681489155","142524152514525",8));
        availabilityRepository.save(new Availability(martinPospisil,
                LocalDateTime.of(2026, 9, 15, 7, 0),
                LocalDateTime.of(2026, 9, 15, 20, 0), ""));
        availabilityRepository.save(new Availability(martinPospisil,
                LocalDateTime.of(2026, 9, 16, 15, 0),
                LocalDateTime.of(2026, 9, 16, 20, 0), ""));

        Member krystinaSolova = memberRepository.save(new Member("Krystyna","Solova","novacek",true,0,"solova1@email.cz","4681489155","142524152514525",8));
        availabilityRepository.save(new Availability(krystinaSolova,
                LocalDateTime.of(2026, 9, 15, 7, 0),
                LocalDateTime.of(2026, 9, 15, 20, 0), ""));
        availabilityRepository.save(new Availability(krystinaSolova,
                LocalDateTime.of(2026, 9, 18, 15, 0),
                LocalDateTime.of(2026, 9, 18, 20, 0), ""));
        availabilityRepository.save(new Availability(krystinaSolova,
                LocalDateTime.of(2026, 9, 21, 7, 0),
                LocalDateTime.of(2026, 9, 21, 20, 0), ""));
        availabilityRepository.save(new Availability(krystinaSolova,
                LocalDateTime.of(2026, 9, 22, 15, 0),
                LocalDateTime.of(2026, 9, 22, 20, 0), ""));

        Member emmaBasova = memberRepository.save(new Member("Emma","Basova","",false,10,"bass1@email.cz","4681489155","142524152514525",8));
        availabilityRepository.save(new Availability(emmaBasova,
                LocalDateTime.of(2026, 9, 23, 15, 0),
                LocalDateTime.of(2026, 9, 23, 20, 0), ""));

        Member saraSimova = memberRepository.save(new Member("Sara","Simova","longterm",true,9,"sarka21@email.cz","4681489155","142524152514525",8));
        availabilityRepository.save(new Availability(saraSimova,
                LocalDateTime.of(2026, 9, 9, 9, 0),
                LocalDateTime.of(2026, 9, 9, 20, 0), ""));
        availabilityRepository.save(new Availability(saraSimova,
                LocalDateTime.of(2026, 9, 12, 9, 0),
                LocalDateTime.of(2026, 9, 12, 20, 0), ""));
        availabilityRepository.save(new Availability(saraSimova,
                LocalDateTime.of(2026, 9, 13, 12, 0),
                LocalDateTime.of(2026, 9, 13, 20, 0), ""));
        Member janVcela = memberRepository.save(new Member("Jan","Vcela","longterm",true,5,"vcela@email.cz","4681489155","142524152514525",8));
        availabilityRepository.save(new Availability(janVcela,
                LocalDateTime.of(2026, 9, 15, 6, 0),
                LocalDateTime.of(2026, 9, 15, 20, 0), ""));
        availabilityRepository.save(new Availability(janVcela,
                LocalDateTime.of(2026, 9, 17, 7, 0),
                LocalDateTime.of(2026, 9, 17, 20, 0), ""));
        availabilityRepository.save(new Availability(janVcela,
                LocalDateTime.of(2026, 9, 18, 9, 0),
                LocalDateTime.of(2026, 9, 18, 12, 0), ""));
        Member ivaNova = memberRepository.save(new Member("Iva","Nova","longterm",true,3,"novaIva22@email.cz","4681489155","142524152514525",8));
        availabilityRepository.save(new Availability(ivaNova,
                LocalDateTime.of(2026, 9, 12, 9, 0),
                LocalDateTime.of(2026, 9, 12, 12, 0), ""));
        availabilityRepository.save(new Availability(ivaNova,
                LocalDateTime.of(2026, 9, 20, 7, 0),
                LocalDateTime.of(2026, 9, 20, 15, 0), ""));
        availabilityRepository.save(new Availability(ivaNova,
                LocalDateTime.of(2026, 9,22 , 9, 0),
                LocalDateTime.of(2026, 9, 22, 12, 0), ""));

        studentRepository.save(new Student("Anna", "Schmidt", "+49", "1701234567", "anna@mail.de",
                "Germany", "FIM", LocalDateTime.of(2026, 9, 14, 10, 30), "LH1234",
                null, "Palachovy koleje", StudentStatus.REGISTERED, airport));
    }
}
