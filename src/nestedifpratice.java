public class nestedifpratice {

    public static void main(String[] args) {
        int age = 20;
        int Salary = 30000;
        int creditScore = 600;


        if (age >= 18) {
            if (Salary >= 35000) {
                if (creditScore >= 750) {
                    System.out.println("Eligible for further loan processing");
                }
            } else {
                System.out.println("Salary requirement not satisfied");
            }
        } else {
            System.out.println("Age requirement not satisfied");
        }


            }
        }




