package com.hospital.hospitalapi.config;

import com.hospital.hospitalapi.entity.*;
import com.hospital.hospitalapi.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    @Bean
    CommandLineRunner seedDatabase(
            DepartmentRepository departmentRepo,
            DoctorRepository doctorRepo,
            DoctorScheduleRepository scheduleRepo,
            PatientRepository patientRepo,
            AppointmentRepository appointmentRepo,
            WardRepository wardRepo,
            BedRepository bedRepo,
            BedAllocationRepository bedAllocationRepo,
            MedicineRepository medicineRepo,
            MedicalHistoryRepository medicalHistoryRepo,
            PrescriptionRepository prescriptionRepo,
            PrescriptionItemRepository prescriptionItemRepo,
            BillRepository billRepo,
            BillItemRepository billItemRepo,
            EmergencyRepository emergencyRepo
    ) {
        return args -> {
            if (departmentRepo.count() > 0) {
                log.info("Database already seeded. Skipping...");
                return;
            }
            log.info("Seeding database with mock data...");

            // ── 1. Departments ──
            List<Department> departments = new ArrayList<>();
            String[][] deptData = {
                {"Cardiology", "Heart and cardiovascular system care", "Dr. Rajesh Sharma", "011-2345001", "Building A, Floor 2"},
                {"Neurology", "Brain, spinal cord and nervous system", "Dr. Priya Nair", "011-2345002", "Building A, Floor 3"},
                {"Orthopedics", "Bones, joints and musculoskeletal system", "Dr. Anil Mehta", "011-2345003", "Building B, Floor 1"},
                {"Pediatrics", "Medical care for infants and children", "Dr. Sunita Reddy", "011-2345004", "Building B, Floor 2"},
                {"Dermatology", "Skin, hair and nail conditions", "Dr. Kavita Joshi", "011-2345005", "Building C, Floor 1"},
                {"ENT", "Ear, nose and throat disorders", "Dr. Vikram Singh", "011-2345006", "Building C, Floor 2"},
                {"Oncology", "Cancer diagnosis and treatment", "Dr. Meera Patel", "011-2345007", "Building D, Floor 1"},
                {"General Medicine", "Primary and internal medicine", "Dr. Ramesh Gupta", "011-2345008", "Building A, Floor 1"}
            };
            for (String[] d : deptData) {
                Department dept = new Department();
                dept.setName(d[0]); dept.setDescription(d[1]); dept.setHeadOfDepartment(d[2]);
                dept.setContactNumber(d[3]); dept.setLocation(d[4]); dept.setIsActive(true);
                departments.add(departmentRepo.save(dept));
            }
            log.info("Seeded {} departments", departments.size());

            // ── 2. Doctors ──
            List<Doctor> doctors = new ArrayList<>();
            Object[][] docData = {
                {"Rajesh","Sharma","LIC-10001","Interventional Cardiology","MD, DM Cardiology","9876500001","rajesh.sharma@hospital.com",0,18,1500.0},
                {"Priya","Nair","LIC-10002","Neurophysiology","MD, DM Neurology","9876500002","priya.nair@hospital.com",1,15,1400.0},
                {"Anil","Mehta","LIC-10003","Joint Replacement","MS Orthopedics","9876500003","anil.mehta@hospital.com",2,20,1200.0},
                {"Sunita","Reddy","LIC-10004","Neonatology","MD Pediatrics","9876500004","sunita.reddy@hospital.com",3,12,1000.0},
                {"Kavita","Joshi","LIC-10005","Cosmetic Dermatology","MD Dermatology","9876500005","kavita.joshi@hospital.com",4,10,900.0},
                {"Vikram","Singh","LIC-10006","Otology","MS ENT","9876500006","vikram.singh@hospital.com",5,14,1100.0},
                {"Meera","Patel","LIC-10007","Surgical Oncology","MS, MCh Oncology","9876500007","meera.patel@hospital.com",6,16,1600.0},
                {"Ramesh","Gupta","LIC-10008","Internal Medicine","MD Medicine","9876500008","ramesh.gupta@hospital.com",7,22,800.0},
                {"Amit","Verma","LIC-10009","Electrophysiology","MD, DM Cardiology","9876500009","amit.verma@hospital.com",0,8,1300.0},
                {"Deepa","Iyer","LIC-10010","Child Neurology","MD Pediatrics, DM Neuro","9876500010","deepa.iyer@hospital.com",1,11,1350.0}
            };
            for (Object[] dd : docData) {
                Doctor doc = new Doctor();
                doc.setFirstName((String)dd[0]); doc.setLastName((String)dd[1]);
                doc.setLicenseNumber((String)dd[2]); doc.setSpecialization((String)dd[3]);
                doc.setQualification((String)dd[4]); doc.setContactNumber((String)dd[5]);
                doc.setEmail((String)dd[6]); doc.setDepartment(departments.get((int)dd[7]));
                doc.setExperienceYears((int)dd[8]); doc.setConsultationFee((double)dd[9]);
                doc.setIsAvailable(true); doc.setIsActive(true);
                doctors.add(doctorRepo.save(doc));
            }
            log.info("Seeded {} doctors", doctors.size());

            // ── 3. Doctor Schedules ──
            String[] days = {"MONDAY","TUESDAY","WEDNESDAY","THURSDAY","FRIDAY","SATURDAY"};
            int schedCount = 0;
            for (Doctor doc : doctors) {
                for (int i = 0; i < 5; i++) {
                    DoctorSchedule s = new DoctorSchedule();
                    s.setDoctor(doc); s.setDayOfWeek(days[i]);
                    s.setStartTime(LocalTime.of(9, 0)); s.setEndTime(LocalTime.of(17, 0));
                    s.setMaxPatients(20); s.setIsActive(true);
                    scheduleRepo.save(s); schedCount++;
                }
            }
            log.info("Seeded {} doctor schedules", schedCount);

            // ── 4. Patients ──
            List<Patient> patients = new ArrayList<>();
            Object[][] patData = {
                {"Aarav","Kumar",LocalDate.of(1990,5,15),0,"Male","9988770001","aarav@email.com","12 MG Road, Delhi","B+","Penicillin","Sita Kumar","9988770099"},
                {"Neha","Sharma",LocalDate.of(1985,8,22),0,"Female","9988770002","neha@email.com","45 Park Street, Mumbai","A-","None","Raj Sharma","9988770098"},
                {"Rohan","Patel",LocalDate.of(2000,1,10),0,"Male","9988770003","rohan@email.com","78 Jubilee Hills, Hyderabad","O+","Sulfa drugs","Meena Patel","9988770097"},
                {"Ananya","Das",LocalDate.of(1978,11,3),0,"Female","9988770004","ananya@email.com","23 Salt Lake, Kolkata","AB+","None","Kumar Das","9988770096"},
                {"Vikash","Singh",LocalDate.of(1995,3,28),0,"Male","9988770005","vikash@email.com","56 Connaught Place, Delhi","A+","Aspirin","Priya Singh","9988770095"},
                {"Priyanka","Jain",LocalDate.of(1988,7,14),0,"Female","9988770006","priyanka@email.com","89 Banjara Hills, Hyderabad","B-","None","Suresh Jain","9988770094"},
                {"Arjun","Reddy",LocalDate.of(2005,9,30),0,"Male","9988770007","arjun@email.com","34 Koramangala, Bangalore","O-","Latex","Lakshmi Reddy","9988770093"},
                {"Divya","Nair",LocalDate.of(1992,12,5),0,"Female","9988770008","divya@email.com","67 Marine Drive, Mumbai","AB-","Ibuprofen","Ravi Nair","9988770092"},
                {"Karan","Malhotra",LocalDate.of(1982,4,18),0,"Male","9988770009","karan@email.com","90 Civil Lines, Jaipur","A+","None","Sunita Malhotra","9988770091"},
                {"Sneha","Bose",LocalDate.of(1998,6,25),0,"Female","9988770010","sneha@email.com","12 Alipore, Kolkata","B+","Codeine","Amit Bose","9988770090"}
            };
            for (Object[] pd : patData) {
                Patient p = new Patient();
                p.setFirstName((String)pd[0]); p.setLastName((String)pd[1]);
                p.setDateOfBirth((LocalDate)pd[2]); p.setAge(0);
                p.setGender((String)pd[4]); p.setContactNumber((String)pd[5]);
                p.setEmail((String)pd[6]); p.setPassword("password123");
                p.setAddress((String)pd[7]); p.setBloodGroup((String)pd[8]);
                p.setAllergies((String)pd[9]); p.setEmergencyContactName((String)pd[10]);
                p.setEmergencyContactNumber((String)pd[11]);
                patients.add(patientRepo.save(p));
            }
            log.info("Seeded {} patients", patients.size());

            // ── 5. Appointments ──
            List<Appointment> appointments = new ArrayList<>();
            String[] statuses = {"SCHEDULED","COMPLETED","COMPLETED","COMPLETED","CANCELLED"};
            String[] reasons = {"Chest pain","Headache","Knee pain","Fever","Skin rash","Ear infection","Follow-up","General checkup","Heart palpitations","Back pain"};
            for (int i = 0; i < 10; i++) {
                Appointment a = new Appointment();
                a.setPatient(patients.get(i)); a.setDoctor(doctors.get(i % doctors.size()));
                a.setDepartment(doctors.get(i % doctors.size()).getDepartment());
                a.setAppointmentDate(LocalDate.now().plusDays(i - 5));
                a.setAppointmentTime(LocalTime.of(9 + i, 0));
                a.setTokenNumber("TKN-2026-" + String.format("%04d", i + 1));
                a.setStatus(statuses[i % statuses.length]);
                a.setReason(reasons[i]); a.setNotes("Patient notes for appointment " + (i + 1));
                appointments.add(appointmentRepo.save(a));
            }
            log.info("Seeded {} appointments", appointments.size());

            // ── 6. Wards ──
            List<Ward> wards = new ArrayList<>();
            Object[][] wardData = {
                {"W-101","GENERAL",20,15,500.0,"Building A, Ground Floor"},
                {"W-102","GENERAL",20,12,500.0,"Building A, Ground Floor"},
                {"W-201","PRIVATE",10,7,2000.0,"Building B, Floor 1"},
                {"W-202","PRIVATE",10,5,2500.0,"Building B, Floor 2"},
                {"ICU-01","ICU",8,3,5000.0,"Building C, Floor 1"},
                {"ICU-02","ICU",6,2,5000.0,"Building C, Floor 1"},
                {"EMR-01","EMERGENCY",12,8,3000.0,"Building A, Basement"}
            };
            for (Object[] wd : wardData) {
                Ward w = new Ward();
                w.setWardNumber((String)wd[0]); w.setWardType((String)wd[1]);
                w.setTotalBeds((int)wd[2]); w.setAvailableBeds((int)wd[3]);
                w.setChargesPerDay((double)wd[4]); w.setLocation((String)wd[5]); w.setIsActive(true);
                wards.add(wardRepo.save(w));
            }
            log.info("Seeded {} wards", wards.size());

            // ── 7. Beds ──
            List<Bed> beds = new ArrayList<>();
            String[] bedStatuses = {"AVAILABLE","OCCUPIED","AVAILABLE","MAINTENANCE","AVAILABLE","OCCUPIED","RESERVED","AVAILABLE","AVAILABLE","OCCUPIED"};
            for (int i = 0; i < 10; i++) {
                Bed b = new Bed();
                b.setWard(wards.get(i % wards.size()));
                b.setBedNumber("BED-" + String.format("%03d", i + 1));
                b.setStatus(bedStatuses[i]); b.setDescription("Standard hospital bed " + (i + 1));
                beds.add(bedRepo.save(b));
            }
            log.info("Seeded {} beds", beds.size());

            // ── 8. Bed Allocations ──
            int allocCount = 0;
            for (int i = 0; i < 4; i++) {
                BedAllocation ba = new BedAllocation();
                ba.setPatient(patients.get(i)); ba.setBed(beds.get(i * 2 + 1));
                ba.setDoctor(doctors.get(i)); ba.setAdmissionDate(LocalDateTime.now().minusDays(5 - i));
                ba.setStatus(i < 2 ? "ADMITTED" : "DISCHARGED");
                ba.setAdmissionReason("Admitted for " + reasons[i]);
                if (i >= 2) {
                    ba.setDischargeDate(LocalDateTime.now().minusDays(1));
                    ba.setDischargeNotes("Patient recovered and discharged.");
                }
                bedAllocationRepo.save(ba); allocCount++;
            }
            log.info("Seeded {} bed allocations", allocCount);

            // ── 9. Medicines ──
            List<Medicine> medicines = new ArrayList<>();
            Object[][] medData = {
                {"Amoxicillin 500mg","Amoxicillin","Antibiotic","Sun Pharma",25.0,500,50,LocalDate.now().plusYears(2),"Broad-spectrum antibiotic","Nausea, diarrhea"},
                {"Paracetamol 650mg","Acetaminophen","Analgesic","Cipla",10.0,1000,100,LocalDate.now().plusYears(1),"Pain reliever and fever reducer","Liver damage in overdose"},
                {"Atorvastatin 20mg","Atorvastatin","Statin","Dr Reddys",45.0,300,30,LocalDate.now().plusMonths(18),"Cholesterol lowering drug","Muscle pain, fatigue"},
                {"Metformin 500mg","Metformin","Antidiabetic","Lupin",15.0,400,40,LocalDate.now().plusYears(2),"Type 2 diabetes management","GI upset"},
                {"Amlodipine 5mg","Amlodipine","Antihypertensive","Mankind",20.0,350,35,LocalDate.now().plusMonths(20),"Blood pressure control","Edema, dizziness"},
                {"Omeprazole 20mg","Omeprazole","PPI","Zydus",18.0,600,60,LocalDate.now().plusYears(1),"Acid reflux treatment","Headache, nausea"},
                {"Cetirizine 10mg","Cetirizine","Antihistamine","Alkem",8.0,800,80,LocalDate.now().plusYears(2),"Allergy relief","Drowsiness"},
                {"Azithromycin 500mg","Azithromycin","Antibiotic","Intas",55.0,200,20,LocalDate.now().plusMonths(15),"Macrolide antibiotic","Diarrhea, stomach pain"}
            };
            for (Object[] md : medData) {
                Medicine m = new Medicine();
                m.setName((String)md[0]); m.setGenericName((String)md[1]); m.setCategory((String)md[2]);
                m.setManufacturer((String)md[3]); m.setUnitPrice((double)md[4]);
                m.setStockQuantity((int)md[5]); m.setReorderLevel((int)md[6]);
                m.setExpiryDate((LocalDate)md[7]); m.setDescription((String)md[8]);
                m.setSideEffects((String)md[9]); m.setIsActive(true);
                medicines.add(medicineRepo.save(m));
            }
            log.info("Seeded {} medicines", medicines.size());

            // ── 10. Medical History ──
            List<MedicalHistory> histories = new ArrayList<>();
            String[][] histData = {
                {"Chest tightness, shortness of breath","Angina Pectoris","Prescribed beta-blockers and lifestyle changes","130/85",null,null,null,null},
                {"Severe headache, visual aura","Migraine with Aura","Prescribed triptans and preventive therapy","120/80",null,null,null,null},
                {"Knee swelling, limited mobility","Osteoarthritis","Physical therapy and anti-inflammatory drugs","125/82",null,null,null,null},
                {"High fever, cough","Viral Bronchitis","Rest, fluids, antipyretics","118/76",null,null,null,null},
                {"Itchy red patches on skin","Contact Dermatitis","Topical corticosteroids","122/78",null,null,null,null}
            };
            for (int i = 0; i < 5; i++) {
                MedicalHistory mh = new MedicalHistory();
                mh.setPatient(patients.get(i)); mh.setDoctor(doctors.get(i));
                mh.setAppointment(appointments.get(i));
                mh.setVisitDate(LocalDateTime.now().minusDays(10 - i));
                mh.setSymptoms(histData[i][0]); mh.setDiagnosis(histData[i][1]);
                mh.setTreatment(histData[i][2]); mh.setBloodPressure(histData[i][3]);
                mh.setTemperature(98.4 + i * 0.3); mh.setPulse(72 + i * 2);
                mh.setWeight(65.0 + i * 5); mh.setHeight(165.0 + i * 3);
                mh.setNotes("Follow-up in 2 weeks recommended.");
                histories.add(medicalHistoryRepo.save(mh));
            }
            log.info("Seeded {} medical histories", histories.size());

            // ── 11. Prescriptions & Prescription Items ──
            int rxCount = 0;
            for (int i = 0; i < 5; i++) {
                Prescription rx = new Prescription();
                rx.setPatient(patients.get(i)); rx.setDoctor(doctors.get(i));
                rx.setMedicalHistory(histories.get(i));
                rx.setPrescriptionDate(LocalDateTime.now().minusDays(10 - i));
                rx.setDiagnosis(histData[i][1]);
                rx.setInstructions("Take medicines as directed after meals.");
                rx.setFollowUpInstructions("Review after 2 weeks.");
                Prescription savedRx = prescriptionRepo.save(rx);

                for (int j = 0; j < 2; j++) {
                    PrescriptionItem pi = new PrescriptionItem();
                    pi.setPrescription(savedRx);
                    pi.setMedicine(medicines.get((i + j) % medicines.size()));
                    pi.setDosage(j == 0 ? "500mg" : "10mg");
                    pi.setFrequency(j == 0 ? "Twice daily" : "Once daily");
                    pi.setDurationDays(j == 0 ? 7 : 14);
                    pi.setQuantity(j == 0 ? 14 : 14);
                    pi.setInstructions("Take after food with water.");
                    prescriptionItemRepo.save(pi);
                }
                rxCount++;
            }
            log.info("Seeded {} prescriptions with items", rxCount);

            // ── 12. Bills & Bill Items ──
            int billCount = 0;
            for (int i = 0; i < 5; i++) {
                Bill bill = new Bill();
                bill.setPatient(patients.get(i));
                bill.setBillNumber("BILL-2026-" + String.format("%04d", i + 1));
                bill.setBillDate(LocalDateTime.now().minusDays(8 - i));
                double total = 2000.0 + i * 500;
                double paid = i < 3 ? total : total / 2;
                bill.setTotalAmount(total); bill.setPaidAmount(paid);
                bill.setBalanceAmount(total - paid);
                bill.setPaymentStatus(paid >= total ? "PAID" : "PARTIAL");
                Bill savedBill = billRepo.save(bill);

                double[] prices = {doctors.get(i).getConsultationFee(), 250.0, 500.0};
                for (int j = 0; j < 3; j++) {
                    BillItem bi = new BillItem();
                    bi.setBill(savedBill);
                    bi.setItemType(j == 0 ? "CONSULTATION" : j == 1 ? "MEDICINE" : "BED_CHARGE");
                    bi.setDescription(j == 0 ? "Doctor consultation fee" : j == 1 ? "Prescribed medicines" : "Ward charges (per day)");
                    bi.setQuantity(j == 2 ? 3 : 1);
                    bi.setUnitPrice(prices[j]);
                    bi.setTotalPrice(prices[j] * (j == 2 ? 3 : 1));
                    billItemRepo.save(bi);
                }
                billCount++;
            }
            log.info("Seeded {} bills with items", billCount);

            // ── 13. Emergencies ──
            Object[][] emergData = {
                {0,0,"CRITICAL","Severe chest pain radiating to left arm","Suspected acute myocardial infarction","IN_TREATMENT"},
                {1,1,"MODERATE","Sudden severe headache with neck stiffness","Rule out meningitis, CT scan ordered","IN_TREATMENT"},
                {2,7,"MINOR","Fell from stairs, ankle swelling","X-ray shows no fracture, soft tissue injury","DISCHARGED"},
                {3,3,"CRITICAL","High fever 104F with seizure in child","Febrile seizure management initiated","ADMITTED"},
                {4,7,"MODERATE","Difficulty breathing, wheezing","Acute asthma exacerbation","IN_TREATMENT"}
            };
            int emrCount = 0;
            for (Object[] ed : emergData) {
                Emergency e = new Emergency();
                e.setPatient(patients.get((int)ed[0])); e.setDoctor(doctors.get((int)ed[1]));
                e.setArrivalTime(LocalDateTime.now().minusHours(12 - emrCount * 2));
                e.setSeverity((String)ed[2]); e.setChiefComplaint((String)ed[3]);
                e.setInitialAssessment((String)ed[4]); e.setStatus((String)ed[5]);
                e.setTreatmentStartTime(LocalDateTime.now().minusHours(11 - emrCount * 2));
                if ("DISCHARGED".equals(ed[5])) {
                    e.setDischargeTime(LocalDateTime.now().minusHours(2));
                    e.setTreatmentNotes("Patient treated and discharged with instructions.");
                }
                emergencyRepo.save(e); emrCount++;
            }
            log.info("Seeded {} emergencies", emrCount);

            log.info("Database seeding completed successfully!");
        };
    }
}