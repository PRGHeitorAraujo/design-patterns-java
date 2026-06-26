package one.digitalinnovation.gof;

import one.digitalinnovation.gof.builder.RoboBuilder;
import one.digitalinnovation.gof.facade.Facade;
import one.digitalinnovation.gof.observer.LogObserver;
import one.digitalinnovation.gof.singleton.SingletonEager;
import one.digitalinnovation.gof.singleton.SingletonLazy;
import one.digitalinnovation.gof.singleton.SingletonLazyHolder;
import one.digitalinnovation.gof.strategy.ComportamentoAgressivo;
import one.digitalinnovation.gof.strategy.ComportamentoDefensivo;
import one.digitalinnovation.gof.strategy.ComportamentoNormal;
import one.digitalinnovation.gof.strategy.Robo;

public class Test {

	public static void main(String[] args) {

		System.out.println("=== SINGLETON ===");

		SingletonLazy lazy = SingletonLazy.getInstancia();
		System.out.println(lazy);
		lazy = SingletonLazy.getInstancia();
		System.out.println(lazy);

		SingletonEager eager = SingletonEager.getInstancia();
		System.out.println(eager);
		eager = SingletonEager.getInstancia();
		System.out.println(eager);

		SingletonLazyHolder lazyHolder = SingletonLazyHolder.getInstancia();
		System.out.println(lazyHolder);
		lazyHolder = SingletonLazyHolder.getInstancia();
		System.out.println(lazyHolder);

		System.out.println("\n=== STRATEGY ===");

		ComportamentoDefensivo defensivo = new ComportamentoDefensivo();
		ComportamentoNormal normal = new ComportamentoNormal();
		ComportamentoAgressivo agressivo = new ComportamentoAgressivo();

		Robo robo = new Robo("Robo-1");
		robo.setComportamento(normal);
		robo.mover();
		robo.mover();
		robo.setComportamento(defensivo);
		robo.mover();
		robo.setComportamento(agressivo);
		robo.mover();
		robo.mover();
		robo.mover();

		System.out.println("\n=== FACADE ===");

		Facade facade = new Facade();
		facade.migrarCliente("Venilton", "14801788");

		System.out.println("\n=== OBSERVER ===");

		Robo roboObservado = new Robo("Robo-2");
		roboObservado.adicionarObservador(new LogObserver());
		roboObservado.setComportamento(normal);
		roboObservado.mover();
		roboObservado.setComportamento(agressivo);
		roboObservado.mover();
		roboObservado.setComportamento(defensivo);
		roboObservado.mover();

		System.out.println("\n=== BUILDER ===");

		Robo roboBuilder = new RoboBuilder()
				.nome("Robo-3")
				.observador(new LogObserver())
				.comportamento(new ComportamentoNormal())
				.build();

		roboBuilder.mover();
		roboBuilder.setComportamento(new ComportamentoAgressivo());
		roboBuilder.mover();
	}
}
