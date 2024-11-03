package be.kdg.water.messages;

import be.kdg.water.messages.config.RabbitMQTopology;
import be.kdg.water.messages.dto.InkoopOrderMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
@RequestMapping("/sender")
public class SenderController {
    private final RabbitTemplate rabbitTemplate;
    private static final Logger logger = Logger.getLogger(SenderController.class.getName());

    public SenderController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping("/inkooporder-opmaken")
    public void sendInkooporderOpmakenMessage(InkoopOrderMessage inkoopOrderMessage) {
        logger.info("Sending inkooporder-opmaken message");
        rabbitTemplate.convertAndSend(RabbitMQTopology.WATER_EXCHANGE, "say.inkooporder-opmaken.*", inkoopOrderMessage);
    }
}
