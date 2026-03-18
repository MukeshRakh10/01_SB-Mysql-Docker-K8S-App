package in.mk;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.mk.one_to_many.CategoryEntity;
import in.mk.one_to_many.CategoryRepository;
import in.mk.one_to_many.ProductEntity;

@SpringBootApplication
public class Application {
	
	public static void save(CategoryRepository repo) {

		List<ProductEntity> prodEntityList = new ArrayList<>();
		
		prodEntityList.add(new ProductEntity(101,"Samsung","NO-Image"));
		prodEntityList.add(new ProductEntity(102,"Oppo","NO-Image"));
		prodEntityList.add(new ProductEntity(103,"Nokia","NO-Image"));
		
		
		CategoryEntity ce = new CategoryEntity();
		ce.setCId(1);
		ce.setCName("Mobiles");
		ce.setProdList(prodEntityList);
		
		repo.save(ce);
		
		System.out.println("Record Successfully Saved ....!!!");

	}

	public static void update(CategoryRepository repo) {
		
		List<ProductEntity> prodEntityList = new ArrayList<>();
		
		prodEntityList.add(new ProductEntity(201,"Samsung-TV","NO-Image"));
		
		
		CategoryEntity ce = new CategoryEntity();
		ce.setCId(2);
		ce.setCName("TV");
		ce.setProdList(prodEntityList);
		
		repo.save(ce);
		System.out.println("Record Successfully Updated ....!!!");
		
	}

	public static void deleteChildRecordById(CategoryRepository repo) {
		
		CategoryEntity categoryList = repo.findById(1).get();
		List<ProductEntity> deleteEntryList = categoryList.getProdList().stream().filter(f->!f.getPId().equals(101)).collect(Collectors.toList());
		deleteEntryList.forEach(e->System.out.println(e));
		categoryList.setProdList(deleteEntryList);
		repo.save(categoryList);
		System.out.println("Record Successfully Deleted .....");
		
	}

	public static void deleteAllChildRecord(CategoryRepository repo) {
		
		CategoryEntity categoryList = repo.findById(1).get();
		categoryList.setProdList(null);
		repo.save(categoryList);
		System.out.println("Record Successfully Deleted .....");

		
	}

	
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		
		System.out.println("Nmaessssssssssss "+context);

		CategoryRepository repo = context.getBean(CategoryRepository.class);
		
		save(repo);
//		update(repo);
//		deleteAllChildRecord(repo);
//		deleteChildRecordById(repo);
		

	}

}
