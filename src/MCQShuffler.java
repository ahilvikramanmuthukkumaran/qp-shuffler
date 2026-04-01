import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MCQShuffler {
    public static List<Question> parseQuestions(String text) {
        List<Question> questions = new ArrayList<>();
        String[] lines = text.split("\r?\n");
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            String[] parts = line.split("\\|");
            if (parts.length < 6) continue;
            String question = parts[0].trim();
            List<String> options = new ArrayList<>();
            options.add(parts[1].trim());
            options.add(parts[2].trim());
            options.add(parts[3].trim());
            options.add(parts[4].trim());
            String correct = parts[5].trim();
            questions.add(new Question(question, options, correct));
        }
        return questions;
    }

    public static List<List<Question>> generateSets(List<Question> questions, int setsCount) {
        List<List<Question>> sets = new ArrayList<>();
        for (int i = 1; i <= setsCount; i++) {
            List<Question> copy = new ArrayList<>();
            for (Question q : questions) copy.add(q.copy());
            Collections.shuffle(copy);
            for (Question q : copy) q.shuffleOptions();
            sets.add(copy);
        }
        return sets;
    }

    public static String createOutputText(List<List<Question>> sets) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < sets.size(); i++) {
            out.append("Set ").append(i + 1).append("\n");
            out.append("==============================\n");
            List<Question> set = sets.get(i);
            for (int qi = 0; qi < set.size(); qi++) {
                Question q = set.get(qi);
                out.append(qi + 1).append(". ").append(q.getText()).append("\n");
                List<String> opts = q.getOptions();
                for (int oi = 0; oi < opts.size(); oi++) {
                    out.append("   ").append((char)('A' + oi)).append(") ").append(opts.get(oi)).append("\n");
                }
                out.append("Answer: ").append(q.getCorrectOption()).append("\n\n");
            }
            out.append("\n");
        }
        return out.toString();
    }
}