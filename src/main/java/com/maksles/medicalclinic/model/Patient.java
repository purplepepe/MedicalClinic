package com.maksles.medicalclinic.model;

import com.maksles.medicalclinic.dto.ChangePasswordCommand;
import com.maksles.medicalclinic.dto.CreatePatientCommand;
import com.maksles.medicalclinic.dto.UpdatePatientCommand;
import com.maksles.medicalclinic.exception.InvalidPasswordException;
import com.maksles.medicalclinic.exception.ValidationException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "patients")
@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String idCardNo;

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private LocalDate birthday;

    //relacja 1:1 - pacjent ma jedno konto użytkownika
    // FK + UNIQUE = jeden user może należeć tylko do jednego pacjenta
    // brak kaskady: usunięcie pacjenta nie usuwa konta usera
    // LAZY: user jest pobierany tylko gdy jest potrzebny (dociągamy go przez @EntityGraph
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    public static Patient create(CreatePatientCommand command) {
        return new Patient(null, command.email(), command.password(), command.idCardNo(), command.firstName(),
                command.lastName(), command.phoneNumber(), command.birthday(), null);
    }

    public void assignUser(User user) {
        this.user = user;
    }

    public void update(UpdatePatientCommand command) {
        if (command.idCardNo() != null && !command.idCardNo().equals(this.idCardNo)) {
            throw new ValidationException("ID card number cannot be changed");
        }
        this.firstName = command.firstName();
        this.lastName = command.lastName();
        this.phoneNumber = command.phoneNumber();
        this.birthday = command.birthday();
    }

    public void changePassword(ChangePasswordCommand command) {
        validatePassword(command);
        this.password = command.newPassword();
    }

    private void validatePassword(ChangePasswordCommand command) {
        if (command.newPassword() == null || command.newPassword().isBlank()) {
            throw new ValidationException("New password cannot be empty");
        }
        if (!this.password.equals(command.oldPassword())) {
            throw new InvalidPasswordException();
        }
        if (command.newPassword().equals(command.oldPassword())) {
            throw new ValidationException("New password must be different from the current one");
        }
    }
}
