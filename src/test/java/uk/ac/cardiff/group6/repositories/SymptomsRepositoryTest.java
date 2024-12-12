//package uk.ac.cardiff.group6.repositories;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;
//import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.junit.jupiter.api.Assertions.assertFalse;
//
//@SpringBootTest
//public class SymptomsRepositoryTest {
//    @Autowired
//    private SymptomsRepository symptomsRepository;
//
//    @Test
//    public void testExistsByCode() {
//        DiseasesTableModel diseasesTableModel =
//                new DiseasesTableModel(
//                        2,
//                        "code",
//                        "Name",
//                        "Symptoms",
//                        null);
//
//        ;
//
//        DiseaseSymptomsTableModel symptom = new DiseaseSymptomsTableModel(
//                0,  // diseaseSymptomId
//                diseasesTableModel,  // disease (foreign key reference)
//                "Test Symptom"  // symptom
//        );
//        symptomsRepository.save(symptom);
//
//@SpringBootTest PUT THIS AT THE TOP LATER
//@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
//@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
//    }
//}
//

