package com.chanochoca.app.service;

import com.chanochoca.app.service.commands.CreateCarCommand;
import com.chanochoca.app.service.commands.UpdateCarPriceCommand;

public interface CarCommandService {
    void handleCreateCarCommand(CreateCarCommand createCarCommand);
    void handleUpdateCarPriceCommand(UpdateCarPriceCommand updateCarPriceCommand);
}
