public class StringBuffers {
    public static void main(String[] args) {

        // Creating StringBuffer object
        StringBuffer sb = new StringBuffer("Cyber");

        // append() – adds text at the end
        sb.append(" Security");
        System.out.println("After append: " + sb);

        // insert() – inserts text at given position
        sb.insert(5, " World");
        System.out.println("After insert: " + sb);

        // replace() – replaces characters between indexes
        sb.replace(6, 11, "Digital");

        
        System.out.println("After replace: " + sb);

        // delete() – deletes characters from index
        sb.delete(6, 13);
        System.out.println("After delete: " + sb);

        // charAt() – returns character at index
        System.out.println("Character at index 2: " + sb.charAt(2));

        // setCharAt() – changes character at index
        sb.setCharAt(0, 'D');
        System.out.println("After setCharAt: " + sb);

        // length() – returns length
        System.out.println("Length: " + sb.length());

        // reverse() – reverses the string
        sb.reverse();
        System.out.println("After reverse: " + sb);

        // reverse again to get original
        sb.reverse();

        // substring() – returns part of the string
        System.out.println("Substring (0 to 6): " + sb.substring(0, 6));

        // toString() – converts StringBuffer to String
        String str = sb.toString();
        System.out.println("Converted to String: " + str);
    }
}
