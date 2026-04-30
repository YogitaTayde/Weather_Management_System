package com.example.demo.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
	import lombok.Data;

	@Data
	@Entity
	public class Weather {
		@Id
		public int id;
		public String name;  
		public int temp;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getTemp() {
			return temp;
		}
		public void setTemp(int temp) {
			this.temp = temp;
		}
		

	}


