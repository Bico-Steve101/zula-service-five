package com.zula.service.five.messages.publisher.command;

import com.zula.service.five.messages.command.ServiceFiveTemplateCommand;
import com.zula.queue.core.CommandPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Example publisher to mirror the admin-side publishing pattern.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceFiveTemplatePublisher {

    private final CommandPublisher commandPublisher;

    public void publish(ServiceFiveTemplateCommand command) {
        log.info("Publishing template command for service-five with sampleField={}", command.getSampleField());
        commandPublisher.sendCommand(command);
    }
}
