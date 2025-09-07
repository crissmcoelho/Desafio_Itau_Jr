package Desafio_Itau_Jr.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/transacao")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;

    }

    @PostMapping
    public ResponseEntity<Void> createTransactio(@Valid @RequestBody TransactionRequest request){
        if(request.getDataHora()isAfter(OffSetDateTime.now())) {
            return ResponseEntity.unprocessableEntity().build;
        }

        transactionService.addTransaction(new Transaction(request.getValor(), request.getDataHora()));
        return ResponseEntity.status(httpStatus.CREATED).build();
        }

    @DeleteMapping
    public ResponseEntity<Void>clearTransactions() {
        transactionService.clearTransactions();
        return ResponseEntity.ok().build(;)
    }
}
