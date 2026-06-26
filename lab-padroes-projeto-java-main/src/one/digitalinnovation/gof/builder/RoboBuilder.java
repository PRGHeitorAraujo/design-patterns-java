package one.digitalinnovation.gof.builder;

import one.digitalinnovation.gof.observer.RoboObserver;
import one.digitalinnovation.gof.strategy.Comportamento;
import one.digitalinnovation.gof.strategy.Robo;

public class RoboBuilder {

	private String nome;
	private Comportamento comportamento;
	private RoboObserver observador;

	public RoboBuilder nome(String nome) {
		this.nome = nome;
		return this;
	}

	public RoboBuilder comportamento(Comportamento comportamento) {
		this.comportamento = comportamento;
		return this;
	}

	public RoboBuilder observador(RoboObserver observador) {
		this.observador = observador;
		return this;
	}

	public Robo build() {
		Robo robo = new Robo(nome);
		if (observador != null) {
			robo.adicionarObservador(observador);
		}
		if (comportamento != null) {
			robo.setComportamento(comportamento);
		}
		return robo;
	}
}
