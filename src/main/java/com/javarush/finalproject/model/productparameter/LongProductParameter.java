package com.javarush.finalproject.model.productparameter;

import com.javarush.finalproject.model.AbstractEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TextProductParameter extends AbstractProductParameter implements AbstractEntity {

    @Column(name = "string_value")
    private String stringValue;

}
