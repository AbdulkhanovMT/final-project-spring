package com.javarush.finalproject.model.user;

import com.javarush.finalproject.model.store.Store;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.minidev.json.annotate.JsonIgnore;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOut {
    private Long id;
    private String firstName;
    private String lastName;
    private String login;
    private String email;
    private String role;
    private String imageUrl;
    private LocalDate birthday;
    private LocalDateTime creationMoment;

    @JsonIgnore
    private List<Long> storeIds;

}
