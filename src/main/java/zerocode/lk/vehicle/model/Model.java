package zerocode.lk.vehicle.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "models")
public class Model {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String model;

    @ManyToOne
    private Type type;

    @ManyToOne
    private Brand brand;

    @OneToMany(mappedBy = "model")
    private List<Vehicle> vehicles;


}
