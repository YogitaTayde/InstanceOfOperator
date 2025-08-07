
public class Test {
	public static void main(String[] args) {
		
		Employee e1=new Employee("yogita", "andhari");
		Employee e2=new Employee("yogita", "andhari");
		System.out.println(e1.equals(e1));
	}
}
	class Employee{
		private String name;
		private String address;
		public boolean equals(Object o) {
			if(this==o)
				return true;
			if(o instanceof Employee) {
			Employee e2=(Employee)o;
			if(this.name==e2.getName()) {
				if(this.address==e2.getAddress())
					return true;
			} 
			return false;
		}
			return false;
		}
		public Employee(String name, String address) {
			super();
			this.name = name;
			this.address = address;
		}
		
		
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		@Override
		public String toString() {
			return "Employee [name=" + name + ", address=" + address + "]";
		}
		
	}
	


