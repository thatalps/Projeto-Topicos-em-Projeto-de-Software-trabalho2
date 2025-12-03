package services.domain.persistence;

import model.Cliente;
import model.ClienteBuilder;

public class ClienteRepository extends AbstractRepository<Cliente, ClienteDTO> {

    public ClienteRepository() {
        super(
                DAOFactory.create(DAOType.CLIENTE),
                ClienteDTO::fromEntity,
                ClienteBuilder::buildFromDTO
        );
    }

    public Cliente findByCPF(Long cpf) {
        var dao = (IClienteDAO) getDAO();
        var dto = dao.findByCPF(cpf);
        return dto == null ? null : convertFromDTO(dto);
    }
}