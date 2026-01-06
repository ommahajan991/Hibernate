package firstProject;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class fileWriter {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(2,1,10);

		try {
			FileWriter fw = new FileWriter("output.txt");

			BufferedWriter bw = new BufferedWriter(fw);
			for (Integer i : li) {
				bw.write(i+"");
				bw.newLine();
				bw.close();
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
