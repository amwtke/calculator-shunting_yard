package com.lichen.calculator;

import org.junit.jupiter.api.Test;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
	@Test
	void endToEndFileIo() throws Exception {
		File in = File.createTempFile("calc-in", ".txt");
		File out = File.createTempFile("calc-out", ".txt");
		try (BufferedWriter w = new BufferedWriter(new FileWriter(in))) {
			w.write("1+2=\n");
			w.write("2*2+3=\n");
			w.write("4*(5+6)/2=\n");
			w.write("1/3=\n");
			w.write("1/0=\n");
			w.write("1+2/(3=\n");
		}
		App.main(new String[]{in.getAbsolutePath(), out.getAbsolutePath()});
		List<String> lines = Files.readAllLines(out.toPath());
		assertEquals("3", lines.get(0));
		assertEquals("7", lines.get(1));
		assertEquals("22", lines.get(2));
		assertEquals("0.3333333333", lines.get(3));
		assertEquals("Error:不能除0", lines.get(4));
		assertEquals("Error:语法错误！", lines.get(5));
	}
}
