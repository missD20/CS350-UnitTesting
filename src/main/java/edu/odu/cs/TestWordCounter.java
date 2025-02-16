package edu.odu.cs;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class TestWordCounter {

    /**
     * Test method basic words
     */
    @Test
    public final void testConstructor() {
        WordCounter wc = new WordCounter();
        assertThat(wc.numberOfDistinctWords(), is(0));
        Iterator<WordCount> iter = wc.iterator();
        assertThat(iter.hasNext(), is(false));
        assertThat(wc.toString(), notNullValue());
    }
    
  @Test
public final void testAddInstance() {
    WordCounter wc = new WordCounter();
    String[] inputs = {"hello", "world", "Hello", "hello"};
    for (String word: inputs) {
        wc.addInstance(word);
    }
    assertThat(wc.numberOfDistinctWords(), is(3));
    assertThat(wc.toString(), containsString("hello"));
    assertThat(wc.toString(), containsString("Hello"));
    assertThat(wc.toString(), containsString("world"));

    WordCount[] expected = { new WordCount("hello", 2),
                             new WordCount("Hello", 1),
                             new WordCount("world", 1)
                           };
    assertThat(wc, containsInAnyOrder(expected));
    assertThat(wc, containsInAnyOrder(expected));
}

    

}
