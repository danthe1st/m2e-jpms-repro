package io.github.danthe1st.repro.m2ejpms.test;

import io.github.danthe1st.repro.m2ejpms.SomeClass;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestClass {
	@Test
	void someTest() {
		Assertions.assertEquals("main", SomeClass.getModuleName());
	}
}
