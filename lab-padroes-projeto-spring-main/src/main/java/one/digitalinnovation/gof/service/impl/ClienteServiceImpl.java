package one.digitalinnovation.gof.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import one.digitalinnovation.gof.event.ClienteEvent;
import one.digitalinnovation.gof.event.ClienteEvent.TipoEvento;
import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.ClienteRepository;
import one.digitalinnovation.gof.model.Endereco;
import one.digitalinnovation.gof.model.EnderecoRepository;
import one.digitalinnovation.gof.service.ClienteService;
import one.digitalinnovation.gof.service.ViaCepService;

@Service
public class ClienteServiceImpl implements ClienteService {

	@Autowired
	private ClienteRepository clienteRepository;
	@Autowired
	private EnderecoRepository enderecoRepository;
	@Autowired
	private ViaCepService viaCepService;
	@Autowired
	private ApplicationEventPublisher eventPublisher;

	@Override
	public Iterable<Cliente> buscarTodos() {
		return clienteRepository.findAll();
	}

	@Override
	public Cliente buscarPorId(Long id) {
		return clienteRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Cliente não encontrado com id: " + id));
	}

	@Override
	public void inserir(Cliente cliente) {
		salvarClienteComCep(cliente);
		eventPublisher.publishEvent(new ClienteEvent(this, TipoEvento.INSERIDO, cliente));
	}

	@Override
	public void atualizar(Long id, Cliente cliente) {
		if (clienteRepository.existsById(id)) {
			cliente.setId(id);
			salvarClienteComCep(cliente);
			eventPublisher.publishEvent(new ClienteEvent(this, TipoEvento.ATUALIZADO, cliente));
		}
	}

	@Override
	public void deletar(Long id) {
		clienteRepository.findById(id).ifPresent(cliente -> {
			clienteRepository.deleteById(id);
			eventPublisher.publishEvent(new ClienteEvent(this, TipoEvento.DELETADO, cliente));
		});
	}

	private void salvarClienteComCep(Cliente cliente) {
		String cep = cliente.getEndereco().getCep();
		Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
			Endereco novoEndereco = viaCepService.consultarCep(cep);
			enderecoRepository.save(novoEndereco);
			return novoEndereco;
		});
		cliente.setEndereco(endereco);
		clienteRepository.save(cliente);
	}
}
