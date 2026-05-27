package io.github.danthe1st.repro.m2ejpms;

public class SomeClass {
	public static String getModuleName() {
		return SomeClass.class.getModule().getName();
	}
}
