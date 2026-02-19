package com.example.bulkhead.controller;

import com.example.bulkhead.service.PaymentService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

@RestController
@RequestMapping("/demo")
public class BulkheadController {

    private final ExecutorService paymentExecutor;
    private final ExecutorService statusExecutor;
    private final PaymentService service;

    public BulkheadController(
            @Qualifier("paymentExecutor") ExecutorService paymentExecutor,
            @Qualifier("statusExecutor") ExecutorService statusExecutor,
            PaymentService service) {
        this.paymentExecutor = paymentExecutor;
        this.statusExecutor = statusExecutor;
        this.service = service;
    }

    @GetMapping("/payment")
    public String payment() {
        try {
            Future<?> future = paymentExecutor.submit(service::processPayment);
            future.get();
            return "PAYMENT DONE";
        } catch (RejectedExecutionException e) {
            service.fastFailPayment();
            return "PAYMENT REJECTED - FALLBACK ACTIVATED";
        } catch (Exception e) {
            return "ERROR";
        }
    }

    @GetMapping("/status")
    public String status() throws Exception {
        Future<?> future = statusExecutor.submit(service::checkStatus);
        future.get();
        return "STATUS OK";
    }
}
