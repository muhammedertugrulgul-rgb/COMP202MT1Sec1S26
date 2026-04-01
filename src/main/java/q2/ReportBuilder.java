package q2;

// File: ReportBuilder.java
public class ReportBuilder {
    private StringBuilder reportContent = new StringBuilder();
    private ReportFormatter formatter;

    public ReportBuilder(ReportFormatter formatter) {
        // TODO: Initialize the formatter
    }

    public ReportBuilder addTitle(String title) {
        // TODO: Use formatter to style the title and append to reportContent
        // Hint: Don't forget to return 'this' for chaining!
        this.title=title;
        System.out.println(title);
        return this;
    }

    public ReportBuilder addContent(String text) {
        // TODO: Use formatter to style the body and append to reportContent
        this.text=text;
        System.out.println(text);
        return this;
    }

    public ReportBuilder addFooter(String note) {
        // TODO: Use formatter to style the footer and append to reportContent
        this.note=note;
        System.out.printf(note);
        return this;
    }

    public String build() {
        // TODO: Return the final string representation
        return reportContent.toString().trim();
    }
}
