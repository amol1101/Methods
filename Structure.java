class Structure{

	/* error: non-static method sayHello()
	 cannot be referenced from a static context */
	 // there fore use static
	 
	 static void sayHello(){
			System.out.print("Hello");
		}

	public static void main(String[] args) {
		sayHello();
	}


}