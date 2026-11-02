package com.fjordflow.gearshare;

import com.fjordflow.gearshare.model.Condition;
import com.fjordflow.gearshare.model.GearItem;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GearshareApplication {

	public static void main(String[] args) {
//		GearItem g = new GearItem(1L, "Swimming", Condition.GOOD, false);
//		g.setAvailable(true);
//		System.out.println(g);
		SpringApplication.run(GearshareApplication.class, args);
	}
}
