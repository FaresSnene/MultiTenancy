package org.rta.multitenancy.dao.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.rta.multitenancy.dao.entity.base.AbstractBaseEntity;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class Student extends AbstractBaseEntity {
    private String firstName;
    private String lastName;
}
