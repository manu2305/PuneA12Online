package JavaProgram;

public class Child extends parent {
public void m1() {
	System.out.println("iam child");
}
public static void main(String[] args) {
	parent p=new Child();
	p.m1();
	
}
}
