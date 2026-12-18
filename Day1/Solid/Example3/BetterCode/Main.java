public class Main {
    public static void main(String[] args) {
        FileProcessor fp = new FileProcessor("../../a.txt");
        TextProcessor textProcessor = new TextProcessor(fp);
        textProcessor.converText();
    }
}
