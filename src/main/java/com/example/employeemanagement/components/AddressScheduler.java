package com.example.employeemanagement.components;

import com.example.employeemanagement.dao.AddressRepository;
import com.example.employeemanagement.entity.Address;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AddressScheduler {
    private final AddressRepository addressRepository;

    public AddressScheduler(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }


    // 1. Fixed Rate: runs every 10000 seconds
    @Scheduled(fixedRate = 10000000)
    public void runFixedRateTask() {
        System.out.println("[FixedRate] Logging all addresses...");
        logAllAddresses();
    }

    // 2. Fixed Delay: waits 15 seconds after the last execution ends
    @Scheduled(fixedDelay = 15000)
    public void runFixedDelayTask() {
        System.out.println("[FixedDelay] Logging all addresses...");
        logAllAddresses();
    }

    // 3. Cron: runs every 1 minute
    @Scheduled(cron = "0 * * * * ?") // every minute at 0 seconds
    public void runCronTask() {
        System.out.println("[Cron] Logging all addresses...");
        logAllAddresses();
    }

    public void logAllAddresses() {
        List<Address> addresses = addressRepository.findAll();

        if (addresses.isEmpty()) {
            System.out.println("No addresses found at this time.");
        } else {
            System.out.println("==== Scheduled Address List ====");
            for (Address address : addresses) {
                System.out.println("City: " + address.getCity()
                        + ", State: " + address.getState()
                        + ", Zip: " + address.getZip());
            }
            System.out.println("===============================");
        }
    }
}


