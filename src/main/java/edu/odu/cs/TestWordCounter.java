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


}
