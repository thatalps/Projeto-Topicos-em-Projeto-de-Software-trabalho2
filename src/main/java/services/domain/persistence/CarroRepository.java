package services.domain.persistence;

import model.Carro;

public class CarroRepository extends AbstractRepository<Carro, CarroDTO> {

    public CarroRepository() {
        super(
                DAOFactory.create(DAOType.CARRO),
                CarroDTO::fromEntity,
                dto -> {
                    Carro carro = Carro.of(dto.placa, dto.modelo, dto.anoFabricacao, dto.km);
                    carro.setId(dto.id);
                    return carro;
                }
        );
    }

    public Carro findByPlaca(String placa) {
        var dao = (ICarroDAO) getDAO();
        var dto = dao.findByPlaca(placa);
        return dto == null ? null : convertFromDTO(dto);
    }
}