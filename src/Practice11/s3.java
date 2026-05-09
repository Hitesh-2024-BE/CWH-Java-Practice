package Practice11;
class Monkey{
	public void jump() {
		System.out.println("jump");
	}
	public void bite() {
		System.out.println("bite");
	}
}

interface basicAnimal{
	public void eat();
	public void sleep();
	}

class Human extends Monkey implements basicAnimal{
    @Override
	public void eat() {
		System.out.println("eat");
	}
    @Override
	public void sleep() {
	 System.out.println("sleep");
	}
	@Override
	public void bite() {
	 System.out.println("bite");
	}
	@Override
	public void jump() {
	 System.out.println("jump");
	}
	
}
public class s3 {
    public static void main(String[] args) {
		Human obj=new Human();
		obj.bite();
		obj.jump();
		obj.sleep();
		obj.eat();
	}

}
