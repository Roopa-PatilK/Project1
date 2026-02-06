package pack2.MultilevelInheritance;

public class Puppy extends Dog
{
	void Play()
	{
		System.out.println("Play");
	}
	public static void main(String[] args) 
	{
		Dog d1=new Dog();
		Puppy p=new Puppy();
		d1.Eat();
		p.Play();
		d1.Bark();
	}
	
}

	


