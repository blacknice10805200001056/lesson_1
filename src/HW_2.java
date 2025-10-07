public class HW_2 {
        public static String permission(int age, int temperature) {
            if (age >= 20 && age <= 45 && temperature >= -20 && temperature <= 30) {
                return "Можно идти гулять";
            }

            else if (age <= 20 && temperature >= 0 && temperature <= 28) {
                return "Можно идти гулять";
            }

            else if (age >= 45 && temperature >= -10 && temperature <= 25) {
                return "Можно идти гулять";
            }
            else
                return "Оставайтесь дома";
        }

        public static int generateRandomAge() {
            return (int) (Math.random() * 100) + 1;
        }

        public static void main(String[] args) {
            System.out.println("permission(23, 10):" + permission(23, 10));
            System.out.println("permission(18, 20):" + permission(18, 20));
            System.out.println("permission(50, -5):" + permission(50, -5));
            System.out.println("permission(30, 35):" + permission(30, 35));
            System.out.println("permission(15, -10):" + permission(15, -10));


            int randomAge1 = generateRandomAge();
            int randomAge2 = generateRandomAge();
            int randomAge3 = generateRandomAge();
            int randomAge4 = generateRandomAge();
            int randomAge5 = generateRandomAge();


            System.out.println("permission(" + randomAge1 + ", 10): " + permission(randomAge1, 10));
            System.out.println("permission(" + randomAge2 + ", -15): " + permission(randomAge2, -15));
            System.out.println("permission(" + randomAge3 + ", 25): " + permission(randomAge3, 25));
            System.out.println("permission(" + randomAge4 + ", 30): " + permission(randomAge4, 30));
            System.out.println("permission(" + randomAge5 + ", 0): " + permission(randomAge5, 0));
        }
        }
