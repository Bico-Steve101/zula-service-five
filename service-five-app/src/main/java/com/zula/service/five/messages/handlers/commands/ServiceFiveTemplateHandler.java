package com.zula.service.five.messages.handlers.commands;

import com.zula.service.five.messages.command.ServiceFiveTemplateCommand;
import com.zula.queue.core.BaseCommandHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Template handler showing how to connect the generated command to your business logic.
 */
@Slf4j
@Component
public class ServiceFiveTemplateHandler extends BaseCommandHandler<ServiceFiveTemplateCommand> {

    @Override
    public void processMessage(ServiceFiveTemplateCommand command) {
        log.info("Handling template command for service-five: {}", command);
        // TODO: add your domain logic here
    }
}
