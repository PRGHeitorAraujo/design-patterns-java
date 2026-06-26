package one.digitalinnovation.gof.observer;

public class LogObserver implements RoboObserver {

    @Override
    public void onComportamentoAlterado(String nomeRobo, String novoComportamento) {
        System.out.println("[LOG] " + nomeRobo + " mudou para comportamento: " + novoComportamento);
    }
}
