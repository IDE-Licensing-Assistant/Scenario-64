
package com.mycompany.app;

import org.apache.commons.text.similarity.FuzzyScore;
import java.util.Locale;

public class FuzzyExample {
    public static void main(String[] args) {
        FuzzyScore fuzzy = new FuzzyScore(Locale.ENGLISH);

        String term  = "Apache Commons Text";
        String query = "apache cmons";

        Integer score = fuzzy.fuzzyScore(term, query);
        System.out.println("FuzzyScore: " + score);
    }
}
