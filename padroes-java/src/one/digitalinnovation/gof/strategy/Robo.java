package one.digitalinnovation.gof.strategy;

import java.util.ArrayList;
import java.util.List;

import one.digitalinnovation.gof.observer.RoboObserver;

public class Robo {

	private String nome;
	private Comportamento comportamento;
	private final List<RoboObserver> observadores = new ArrayList<>();

	public Robo(String nome) {
		this.nome = nome;
	}

	public void adicionarObservador(RoboObserver observador) {
		observadores.add(observador);
	}

	public void setComportamento(Comportamento comportamento) {
		this.comportamento = comportamento;
		notificarObservadores(comportamento.getClass().getSimpleName());
	}

	public void mover() {
		comportamento.mover();
	}

	private void notificarObservadores(String nomeComportamento) {
		for (RoboObserver obs : observadores) {
			obs.onComportamentoAlterado(nome, nomeComportamento);
		}
	}
}
