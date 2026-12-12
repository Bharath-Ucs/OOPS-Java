class even {

public static void main(){

int[] n = { 10, 5, 7, 8};

int i = 0;
while(i < 4) {
	if(n[i]%2 == 0){
		System.out.println(n[i] + " is even");
	} else {
		System.out.println(n[i] + " is odd");
	}
 	i++;
   }

  }

}