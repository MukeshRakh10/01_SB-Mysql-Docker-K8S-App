package in.mk.one_to_many;

import java.util.List;

import org.hibernate.annotations.Cascade;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "one_to_many_category") 
public class CategoryEntity {
	
	@Id
	@Column(name ="category_id")
	private Integer cId;
	
	@Column(name ="category_name")
	private String cName;
	
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER,orphanRemoval = true)
	@JoinColumn(name = "category_id_fk" ,referencedColumnName = "category_id")
	//joinColumn : It used to represent foreign key.
	//column name : defined foreign key name which is defined in productEntity table. 
	//referencedColumnName : Primary key column name which is defined in CategoryEntity.
	private List<ProductEntity> prodList;
	

}
