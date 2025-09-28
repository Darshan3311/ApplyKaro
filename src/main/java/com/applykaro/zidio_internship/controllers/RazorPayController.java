package com.applykaro.zidio_internship.controllers;

import com.applykaro.zidio_internship.services.RazorPayService;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/razorpay")
@Tag(name = "RazorPay Payment", description = "APIs for RazorPay payment integration including order creation and webhook handling")
public class RazorPayController {

    @Autowired
    private RazorPayService razorPayService;

    @Value("${razorpay.webhook.secret}")
    private String webhookSecret;

    @PostMapping("/payment/webhook")
    @Operation(
        summary = "Handle RazorPay Webhook",
        description = "Endpoint to handle payment webhooks from RazorPay. This endpoint verifies the webhook signature and processes payment updates."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Webhook processed successfully",
                    content = @Content(mediaType = "text/plain", schema = @Schema(type = "string"))),
        @ApiResponse(responseCode = "400", description = "Invalid webhook signature",
                    content = @Content(mediaType = "text/plain", schema = @Schema(type = "string")))
    })
    public ResponseEntity<String> handleWebhook(
            @Parameter(description = "Webhook payload from RazorPay", required = true)
            @RequestBody String payload,
            @Parameter(description = "RazorPay signature header for verification", required = true)
            @RequestHeader("X-Razorpay-Signature") String signature) {

        try {
            Utils.verifyWebhookSignature(payload, signature, webhookSecret);
            // Process the webhook payload here
            // You can add your business logic to handle payment updates

            return ResponseEntity.ok("Webhook received successfully");
        } catch (RazorpayException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid signature");
        }
    }

    @PostMapping("/create-order")
    @Operation(
        summary = "Create RazorPay Order",
        description = "Creates a new payment order in RazorPay system. Returns the order details including order ID that can be used for payment processing."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Order created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(type = "string"))),
        @ApiResponse(responseCode = "500", description = "Failed to create order",
                    content = @Content(mediaType = "text/plain", schema = @Schema(type = "string")))
    })
    public ResponseEntity<String> createOrder(
            @Parameter(description = "Payment amount in rupees (e.g., 100.0 for ₹100)", required = true, example = "100.0")
            @RequestParam Double amount,
            @Parameter(description = "Currency code", required = true, example = "INR")
            @RequestParam String currency,
            @Parameter(description = "Unique receipt identifier for this order", required = true, example = "order_001")
            @RequestParam String receipt) {

        try {
            String orderJson = razorPayService.createOrder(amount, currency, receipt);
            return ResponseEntity.ok(orderJson);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to create order: " + e.getMessage());
        }
    }
}
