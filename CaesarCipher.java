class CaesarCipher {

    public static StringBuffer encrypt(String text, int s) {
        StringBuffer result = new StringBuffer();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isUpperCase(c)) {
                char ch = (char)(((c - 'A' + s) % 26) + 'A');
                result.append(ch);
            } else {
                char ch = (char)(((c - 'a' + s) % 26) + 'a');
                result.append(ch);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String text = "ATTACKATONCE";
        int s = 4;

        System.out.println("Text : " + text);
        System.out.println("Shift : " + s);
        System.out.println("Cipher: " + encrypt(text, s));
    }
}
