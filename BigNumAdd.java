/**
 * 大数相加
 */
public class BigNumAdd {
    public static void main(String[] args) {
        String add = add("123456789", "987654321");
        System.out.println(add);
    }

    /**
     * 大数相加
     */
    public static String add(String a, String b) {
        StringBuffer sb = new StringBuffer();
        int aLg = a.length() - 1;
        int bLg = b.length() - 1;
        int x = 0;

        while (aLg >= 0 || bLg >= 0) {
            int aNum = aLg < 0 ? 0 : a.charAt(aLg) - '0';
            int bNum = bLg < 0 ? 0 : b.charAt(bLg) - '0';

            int sum = aNum + bNum;
            sb.append(sum % 10 + x);
            x = sum / 10;
            aLg--;
            bLg--;
        }
        return sb.reverse().toString();
    }
}