//package net.atos.alif.services.impl;
//
//import net.atos.alif.dto.FraisInscriptionMensualiteDTO;
//import net.atos.alif.exception.EntityNotFoundException;
//import net.atos.alif.exception.InvalidEntityException;
//import net.atos.alif.mappers.FraisInscriptionMensualiteMapper;
//import net.atos.alif.repository.FraisInscriptionMensualiteRepository;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;//10
//
//import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.Mockito.*;//5
//
//import java.math.BigDecimal;//1
//
//@ExtendWith(MockitoExtension.class)
//class FraisInscriptionMensualiteServiceImplTest {
//
//	@Mock
//	private FraisInscriptionMensualiteRepository fraisInscriptionMensualiteRepository;
//	@Mock
//	private FraisInscriptionMensualiteMapper fraisInscriptionMensualiteMapper;
//	@InjectMocks
//	private FraisInscriptionMensualiteServiceImpl fraisInscriptionMensualiteService;
//
//
//	@Test
//	void TestCreateFraisInscriptionMensualiteWithSuccess() {
//
//		FraisInscriptionMensualiteDTO expedted = FraisInscriptionMensualiteDTO.builder().id(1L).niveauId(1L)
//				.programmeId(1L).mensualite(new BigDecimal(10000)).fraisInscription(new BigDecimal(10000))
//				.description("test frais").build();
//
//		FraisInscriptionMensualiteDTO fraisInscriptionMensualiteDTO = fraisInscriptionMensualiteService
//				.createFraisInscriptionMensualite(expedted);
//		assertNotNull(fraisInscriptionMensualiteDTO);
//		assertNotNull(fraisInscriptionMensualiteDTO.getId());
//		assertEquals(expedted.getId(), fraisInscriptionMensualiteDTO.getId());
//		assertEquals(expedted.getNiveau(), fraisInscriptionMensualiteDTO.getNiveau());
//		assertEquals(expedted.getProgramme(), fraisInscriptionMensualiteDTO.getProgramme());
//		assertEquals(expedted.getMensualite(), fraisInscriptionMensualiteDTO.getMensualite());
//		assertEquals(expedted.getFraisInscription(), fraisInscriptionMensualiteDTO.getFraisInscription());
//		assertEquals(expedted.getDescription(), fraisInscriptionMensualiteDTO.getDescription());
//	}
//
//	@Test
//	void testUpdateFraisInscriptionMensualiteWithSuccess() {
//		FraisInscriptionMensualiteDTO expedted = FraisInscriptionMensualiteDTO.builder().id(1L).niveauId(1L)
//				.programmeId(1L).mensualite(new BigDecimal(10000)).fraisInscription(new BigDecimal(10000))
//				.description("test frais").build();
//
//		FraisInscriptionMensualiteDTO fraisInscriptionMensualiteDTO = fraisInscriptionMensualiteService
//				.updateFraisInscriptionMensualite(expedted);
//		assertNotNull(fraisInscriptionMensualiteDTO);
//		assertNotNull(fraisInscriptionMensualiteDTO.getId());
//		assertEquals(expedted.getId(), fraisInscriptionMensualiteDTO.getId());
//		assertEquals(expedted.getNiveau(), fraisInscriptionMensualiteDTO.getNiveau());
//		assertEquals(expedted.getProgramme(), fraisInscriptionMensualiteDTO.getProgramme());
//		assertEquals(expedted.getMensualite(), fraisInscriptionMensualiteDTO.getMensualite());
//		assertEquals(expedted.getFraisInscription(), fraisInscriptionMensualiteDTO.getFraisInscription());
//		assertEquals(expedted.getDescription(), fraisInscriptionMensualiteDTO.getDescription());
//	}
//
//	@Test
//	void testUpdateFraisInscriptionMensualiteWithException() {
//		FraisInscriptionMensualiteDTO expedted = FraisInscriptionMensualiteDTO.builder().id(1L).niveauId(1L)
//				.programmeId(1L).mensualite(new BigDecimal(10000)).fraisInscription(new BigDecimal(10000))
//				.description("test frais").build();
//
//		Throwable exception = assertThrows(InvalidEntityException.class,
//				() -> fraisInscriptionMensualiteService.updateFraisInscriptionMensualite(expedted));
//
//		assertEquals("id founis est null", exception.getMessage());
//	}
//
//	@Test
//	void testFindFraisInscriptionMensualiteByIdWithSucces() {
//
//		FraisInscriptionMensualiteDTO expected = fraisInscriptionMensualiteService
//				.findFraisInscriptionMensualiteById(2L);
//
//		assertNotNull(expected);
//		assertNotNull(expected.getId());
//
//	}
//
//	@Test
//	void testFindFraisInscriptionMensualiteByIdWithException() {
//
//		Throwable expected = assertThrows(EntityNotFoundException.class,
//				() -> fraisInscriptionMensualiteService.findFraisInscriptionMensualiteById(2L));
//
//		assertEquals("Pas de FraisInscriptionMensualite avec ID = 1 trouvé dans la base de donnée",
//				expected.getMessage());
//	}
//
//	@Test
//	void testDeleteFraisInscriptionMensualiteWithException() {
//
//		assertThrows(EntityNotFoundException.class,
//				() -> fraisInscriptionMensualiteService.deleteFraisInscriptionMensualite(2L));
//	}
//
//	@Test
//	void testDeleteFraisInscriptionMensualiteWithsuccess() {
//
//		FraisInscriptionMensualiteDTO initialFrais = FraisInscriptionMensualiteDTO.builder().id(1L).niveau(1L)
//				.programmeId(1L).mensualite(new BigDecimal(10000)).fraisInscription(new BigDecimal(10000))
//				.description("test frais").build();
//
//		FraisInscriptionMensualiteDTO fraisToDelete = fraisInscriptionMensualiteService
//				.createFraisInscriptionMensualite(initialFrais);
//
//		assertDoesNotThrow(
//				() -> fraisInscriptionMensualiteService.deleteFraisInscriptionMensualite(fraisToDelete.getId()));
//	}
//
//}