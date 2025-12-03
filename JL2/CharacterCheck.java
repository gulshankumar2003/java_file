class CharacterCheck {
    public static void main(String[] args) {
        char ch = '#';
        String result = (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') ? ((ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'|| ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') ? "Vowel" : "Consonant") : (ch >= '0' && ch <= '9') ? "Digit" : "Special Symbol";
        System.out.println("Character is: " + result);
    }
}