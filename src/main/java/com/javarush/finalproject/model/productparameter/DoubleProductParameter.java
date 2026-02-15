package com.javarush.finalproject.model.productparameter;

import com.javarush.finalproject.model.AbstractEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LongProductParameter extends AbstractProductParameter implements AbstractEntity {

    @Column(name = "long_value")
    private Long longValue;

}
