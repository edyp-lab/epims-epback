package fr.edyp.epims.transfer.cli;

import com.beust.jcommander.Parameter;

public class BackPimsArgs {

	@Parameter(names = "-f", description = "Chemin absolu ou relatif vers le fichier de l'analyse", required = true)
	private String filename;

	@Parameter(names = {"-process", "-p"}, description = "Nom du processus à associer à l'acquisition. Entrer STUDY_PROCESS pour appliquer le processus par défaut pour l'étude")
	private String processName;

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}
}
