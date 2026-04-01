package q2;

// File: PlainTextFormatter.java
public class PlainTextFormatter implements ReportFormatter {

    @Override
    public String formatHeader(String title) {
        // TODO: Return the title prefixed with "TITLE: "
        return "TITLE" + title;
    }

    @Override
    public String formatBody(String content) {
        // TODO: Return the body prefixed with "BODY: "
        return "BODY"+ content;
    }

    @Override
    public String formatFooter(String footer) {
        // TODO: Return the footer prefixed with "FOOTER: "
        return "FOOTER" + footer;
    }
}