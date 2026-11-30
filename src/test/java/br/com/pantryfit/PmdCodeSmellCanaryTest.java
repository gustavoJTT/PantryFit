package br.com.pantryfit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PmdCodeSmellCanaryTest {

    @Test
    void indexedArrayLoopIsKeptAsPmdDetectionCanary() {
        String[] ingredients = {"rice", "beans"};
        int totalLength = 0;

        for (int index = 0; index < ingredients.length; index++) {
            totalLength += ingredients[index].length();
        }

        assertEquals(9, totalLength);
    }
}
