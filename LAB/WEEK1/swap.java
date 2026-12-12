class swap {
public static void main (){
	int a = 10;
	int b = 20;
	int temp;
	System.out.println("Before Swapping \n" + "a = " + a + "\n" + "b = " + b);
	temp = a;
	a = b;
	b = temp;
	System.out.println("After Swapping \n" + "a = " + a + "\n" + "b = " + b);
}

}