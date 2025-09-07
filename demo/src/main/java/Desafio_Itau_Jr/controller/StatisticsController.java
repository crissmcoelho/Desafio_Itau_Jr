package Desafio_Itau_Jr.controller;


@RestController
RequestMapping("/estatistica")

public class StatisticsController {

    private final TransactionService transactionService;
    
    public StatisticsController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }


    @GetMapping
    public ResponseEntity<StatisticsResponse> getStatistics() {
        DoubleSumaryStatistics stats = transactionService.getStatistics();
        return ResponseEntity.ok(new StatisticsResponse(stats))             
        }
}