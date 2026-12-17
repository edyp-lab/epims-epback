package fr.edyp.epims.transfer.cli;

import com.beust.jcommander.Parameter;

import java.util.ArrayList;
import java.util.List;

public class BackPimsArgs {

	@Parameter(names = "-f", description = "Chemin absolu ou relatif vers le fichier de l'analyse", required = true)
	private String filename;

	@Parameter(names = {"-process", "-p"}, description = "Noms des processus à associer à l'acquisition. Entrer STUDY_PROCESS pour appliquer le processus par défaut pour l'étude", variableArity = true)
	private List<String> processNames = new ArrayList<>();

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public List<String> getProcessNames() {
		return processNames;
	}

	public void setProcessNames(List<String> processNames) {
		this.processNames = processNames;
	}
}
