package com.programacion.ditribuida.customers.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "recommend",
        url = "${services.recommend.url}"
)
public interface RecommendClient {

    @GetMapping("/recommend/{customerId}")
    List<String> getRecommendations(@PathVariable Long customerId);
}