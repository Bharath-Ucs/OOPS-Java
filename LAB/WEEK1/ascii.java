class ascii {

public static void main() {

char[] a = {'A' , 'B' , 'z' , 'e' , '1' };
int n = a.length;
int i = 0;
while(i < n){
System.out.println("ASCII value of " + a[i] +" is " + ((int)a[i]) );
i++;
}

}

}