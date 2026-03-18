package in.mk;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class AccountPK implements Serializable{

	private Integer account_type;
	private String account_name;
}
