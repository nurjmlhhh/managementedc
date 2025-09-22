package com.project.managementedc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.managementedc.entity.TerminalEDC;
import com.project.managementedc.repository.TerminalEDCRepository;


@Service
public class TerminalEDCService {

    @Autowired
    TerminalEDCRepository terminalEDCRepository;

    public TerminalEDC save(TerminalEDC terminal){
        return terminalEDCRepository.save(terminal);
    }
    public List<TerminalEDC> findAll(){
        return terminalEDCRepository.findAll();
    }

    public TerminalEDC findById(Long id){
        return terminalEDCRepository.findById(id).orElseThrow(()-> new RuntimeException("Terminal not found"));
    }

    public TerminalEDC update(Long id, TerminalEDC update){
        TerminalEDC exiting = findById(id);
        exiting.setTerminalId(update.getTerminalId());
        exiting.setLocation(update.getLocation());
        exiting.setStatus(update.getStatus());
        exiting.setMerchantId(update.getMerchantId());
        exiting.setModel(update.getModel());
        exiting.setSerialNumber(update.getSerialNumber());
        exiting.setFirmwareVersion(update.getFirmwareVersion());
        exiting.setConnectionType(update.getConnectionType());
        exiting.setIpAddress(update.getIpAddress());
        exiting.setInstalledDate(update.getInstalledDate());
        exiting.setLastUpdate(update.getLastUpdate());
        return terminalEDCRepository.save(exiting);
    }

    public void delete(Long id){
        terminalEDCRepository.deleteById(id);
    }
    public boolean existsByTerminalId(String terminalId) {
        return terminalEDCRepository.existsByTerminalId(terminalId);
    }
}

