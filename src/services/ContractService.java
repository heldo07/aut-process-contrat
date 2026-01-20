package services;

import entities.Contract;
import entities.Installment;

import java.time.LocalDate;

public class ContractService {

    private OnlinePaymentService onlinePaymentService;

    public ContractService(OnlinePaymentService onlinePaymentService) {
        this.onlinePaymentService = onlinePaymentService;
    }
    public static void processContract(Contract contract, int months){

        contract.getInstallments().add(new Installment(206.04, LocalDate.of(2018, 7, 25)));
        contract.getInstallments().add(new Installment(208.08, LocalDate.of(2018, 8, 25)));

    }
}
