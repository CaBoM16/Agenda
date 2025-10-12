package cr.ac.una.agenda.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class AgendaService {
    private final WebClient client;

    public AgendaService (WebClient.Builder builder) {
        // Nota: “http://app-b” es el NOMBRE de la app registrada en Eureka
        this.client = builder.baseUrl("http://prologapi").build();
    }

    public Integer sum(int a, int b) {
        return client.get()
                .uri(uri -> uri.path("/api/sum").queryParam("a", a).queryParam("b", b).build())
                .retrieve()
                .bodyToMono(Integer.class)
                .block(); // bloqueante (simple)
    }
}

