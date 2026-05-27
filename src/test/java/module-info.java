module test {
	requires main;
	requires org.junit.jupiter.api;
	
	opens io.github.danthe1st.repro.m2ejpms.test to org.junit.platform.commons;
}