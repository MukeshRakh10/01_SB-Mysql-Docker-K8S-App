package in.mk.one_to_many;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "one_to_many_product")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProductEntity {
	
	@Id
	@Column(name ="prod_id")
	private Integer pId;
	
	@Column(name ="prod_name")
	private String prodName;
	
	@Transient
	@Column(name ="prod_image")
	private String prodImage;
	
	

}
